#version 330
#extension GL_ARB_separate_shader_objects : require

#include <nexo_test:test_ubo.glsl>

layout(location = 0) in vec4 fColor;

layout(location = 0) out vec4 fragColor;

void main() {
    fragColor = fColor * ColorModulator;
}
