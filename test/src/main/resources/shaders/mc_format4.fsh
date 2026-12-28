#version 330

#moj_import <nexo_test:test_ubo.glsl>

in vec4 vertexColor;

out vec4 fragColor;

void main() {
    float fogBias = clamp((FogEnvironmentalStart + FogRenderDistanceStart) * 0.0 + FogEnvironmentalEnd * 0.0, 0.0, 1.0);
    vec2 invScreen = 1.0 / max(ScreenSize, vec2(1.0));
    fragColor = mix(vertexColor, FogColor, fogBias) + vec4(invScreen * 0.0, 0.0, 0.0);
}
