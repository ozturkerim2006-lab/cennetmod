package com.cennetmod.v12.adapter;

import com.cennetmod.PegasusBileti;
import com.cennetmod.ZifiriMesale;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.LightBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = "cennetmod", bus = Mod.EventBusSubscriber.Bus.FORGE)
public final class CennetV12GameplayAdapter {
    // Feature flag: false yapilirsa eski PegasusBileti akisina guvenli fallback doner
    public static boolean USE_V12_PEGASUS_ENTITY = true;

    private static final Map<UUID, BlockPos> LAST_TORCH_LIGHT_POS = new ConcurrentHashMap<>();
    private static final Map<UUID, Long> WEB_EVENT_COOLDOWN = new ConcurrentHashMap<>();

    @SubscribeEvent
    public static void onPegasusTicketUse(PlayerInteractEvent.RightClickItem event) {
        if (!USE_V12_PEGASUS_ENTITY) return;
        if (!(event.getItemStack().getItem() instanceof PegasusBileti)) return;
        if (event.getLevel().isClientSide()) return;
        ServerLevel sl = (ServerLevel) event.getLevel();
        Player p = event.getEntity();
        if (p.isPassenger() || p.getCooldowns().isOnCooldown(event.getItemStack().getItem())) return;

        Vec3 ahead = p.position().add(p.getLookAngle().multiply(1, 0, 1).normalize().scale(3.0));
        BlockPos safe = findSafeGround(sl, BlockPos.containing(ahead));
        PegasusCarriageEntity carriage = CennetV12Registry.PEGASUS_CARRIAGE.create(sl);
        if (carriage != null) {
            carriage.moveTo(safe.getX() + 0.5, safe.getY(), safe.getZ() + 0.5, p.getYRot(), 0.0F);
            sl.addFreshEntity(carriage);
            p.startRiding(carriage);
            sl.playSound(null, safe, SoundEvents.HORSE_ARMOR, SoundSource.PLAYERS, 1.0F, 1.15F);
            p.sendSystemMessage(Component.literal("§ePegasus Arabası çağrıldı ve binildi."));
            p.getCooldowns().addCooldown(event.getItemStack().getItem(), 40);
            event.setCancellationResult(InteractionResult.SUCCESS);
            event.setCanceled(true);
        }
    }

    private static BlockPos findSafeGround(ServerLevel sl, BlockPos base) {
        for (int dy = -2; dy <= 5; dy++) {
            BlockPos p = base.offset(0, dy, 0);
            if (!sl.isEmptyBlock(p.below()) && sl.isEmptyBlock(p) && sl.isEmptyBlock(p.above())) {
                return p;
            }
        }
        return base;
    }

    // Olay tabanli (yalnizca konum veya esya degistiginde) Zifiri Mesale isik guncellemesi + Ag olayi
    @SubscribeEvent
    public static void onPlayerTick(TickEvent.PlayerTickEvent event) {
        if (event.phase != TickEvent.Phase.END) return;
        Player p = event.player;
        if (!(p.level() instanceof ServerLevel sl)) return;

        boolean holdingTorch = (p.getMainHandItem().getItem() instanceof ZifiriMesale)
            || (p.getOffhandItem().getItem() instanceof ZifiriMesale);
        BlockPos curPos = p.blockPosition().above();
        BlockPos prev = LAST_TORCH_LIGHT_POS.get(p.getUUID());

        if (holdingTorch) {
            if (!curPos.equals(prev)) {
                clearTorchLight(sl, prev);
                if (sl.isEmptyBlock(curPos)) {
                    BlockState ls = Blocks.LIGHT.defaultBlockState().setValue(LightBlock.LEVEL, 11);
                    sl.setBlock(curPos, ls, 2);
                    LAST_TORCH_LIGHT_POS.put(p.getUUID(), curPos);
                }
            }
        } else if (prev != null) {
            clearTorchLight(sl, prev);
            LAST_TORCH_LIGHT_POS.remove(p.getUUID());
        }

        // Zifiri Bataklik ag olayi (20-45 sn cooldown, 8-18 blok mesafe, 1-3 ag orumcegi)
        if (p.tickCount % 100 == 0 && sl.dimension().location().getPath().equals("zifiri_bataklik")) {
            long now = sl.getGameTime();
            long nextOk = WEB_EVENT_COOLDOWN.getOrDefault(p.getUUID(), 0L);
            if (now >= nextOk && sl.random.nextFloat() < 0.25F) {
                WEB_EVENT_COOLDOWN.put(p.getUUID(), now + (20 + sl.random.nextInt(26)) * 20L);
                double ang = sl.random.nextDouble() * Math.PI * 2.0;
                double dist = 8.0 + sl.random.nextDouble() * 10.0;
                BlockPos sp = findSafeGround(sl, BlockPos.containing(p.getX() + Math.cos(ang) * dist, p.getY(), p.getZ() + Math.sin(ang) * dist));
                sl.playSound(null, sp, SoundEvents.SPIDER_AMBIENT, SoundSource.HOSTILE, 0.9F, 1.3F);
                int cnt = 1 + sl.random.nextInt(3);
                for (int i = 0; i < cnt; i++) {
                    AgOrumcegiEntity spider = CennetV12Registry.AG_ORUMCEGI.create(sl);
                    if (spider != null) {
                        spider.moveTo(sp.getX() + 0.5, sp.getY(), sp.getZ() + 0.5, sl.random.nextFloat() * 360F, 0F);
                        sl.addFreshEntity(spider);
                    }
                }
            }
        }
    }

    @SubscribeEvent
    public static void onLogout(PlayerEvent.PlayerLoggedOutEvent event) {
        if (event.getEntity().level() instanceof ServerLevel sl) {
            clearTorchLight(sl, LAST_TORCH_LIGHT_POS.remove(event.getEntity().getUUID()));
        }
    }

    private static void clearTorchLight(ServerLevel sl, BlockPos pos) {
        if (pos != null && sl.getBlockState(pos).is(Blocks.LIGHT)) {
            sl.setBlock(pos, Blocks.AIR.defaultBlockState(), 2);
        }
    }
}
