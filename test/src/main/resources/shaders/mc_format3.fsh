#version 150

in vec4 texProj0;

out vec4 fragColor;

void main() {
    fragColor = vec4(texProj0.xy, 0.0, 1.0);
}
