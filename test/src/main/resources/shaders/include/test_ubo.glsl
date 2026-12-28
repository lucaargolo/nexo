#version 330

layout(std140) uniform TestTransforms {
    mat4 ModelViewMat;
    mat4 ProjMat;
    vec4 ColorModulator;
};

layout(std140) uniform TestFogAndGlobals {
    vec4 FogColor;
    float FogEnvironmentalStart;
    float FogRenderDistanceStart;
    float FogEnvironmentalEnd;
    vec2 ScreenSize;
};
