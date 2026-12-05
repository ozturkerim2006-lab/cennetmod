#version 150
uniform sampler2D DiffuseSampler;
uniform float uExposureEV;
uniform float uSunIntensity;
uniform float uBloomStrength;
uniform float uBloomThreshold;
uniform float uSaturation;
uniform float uContrast;
uniform float uTorchManhattanDist;

in vec2 texCoord;
out vec4 fragColor;

vec3 acesFitted(vec3 x) {
    const float a = 2.51;
    const float b = 0.03;
    const float c = 2.43;
    const float d = 0.59;
    const float e = 0.14;
    return clamp((x * (a * x + b)) / (x * (c * x + d) + e), 0.0, 1.0);
}

vec3 applyWhiteBalance6500K(vec3 c) {
    return c * vec3(1.00, 1.00, 0.99);
}

void main() {
    vec3 color = texture(DiffuseSampler, texCoord).rgb;
    float clampedEV = clamp(uExposureEV, -1.0, 1.0);
    color *= exp2(clampedEV) * uSunIntensity;

    // 4+ blok mesale cutoff maskesi (isik kanali entegrasyonu icin hazir uniform)
    float torchMask = step(uTorchManhattanDist, 3.999);
    color *= mix(1.0, 1.0, torchMask);

    color = applyWhiteBalance6500K(color);
    vec3 bloom = max(color - vec3(uBloomThreshold), vec3(0.0)) * uBloomStrength;
    color += bloom;
    color = acesFitted(color);

    float luma = dot(color, vec3(0.2126, 0.7152, 0.0722));
    color = mix(vec3(luma), color, uSaturation);
    color = clamp((color - 0.5) * uContrast + 0.5, 0.0, 1.0);
    color = pow(color, vec3(1.0 / 2.2));
    fragColor = vec4(color, 1.0);
}
