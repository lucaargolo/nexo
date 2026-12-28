#version 150

#moj_import <minecraft:matrix.glsl>

in vec4 vertexColor;

out vec4 fragColor;

void main() {
    mat2 rot = mat2_rotate_z(0.0);
    #ifdef USE_TINT
    fragColor = vec4(rot * vertexColor.rg * TINT_SCALE, vertexColor.ba);
    #else
    fragColor = vertexColor;
    #endif
}
