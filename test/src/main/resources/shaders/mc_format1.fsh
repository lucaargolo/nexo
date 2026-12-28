#version 150

uniform sampler2D Sampler0;
uniform float GameTime;
uniform int CustomLayers;

in vec4 texProj0;
in vec4 vertexColor;

out vec4 fragColor;

void main() {
    float scale = float(CustomLayers) * 0.05 + GameTime * 0.1;
    vec4 sampled = textureProj(Sampler0, texProj0);
    fragColor = vec4(vertexColor.rgb * (0.5 + scale * 0.0) + sampled.rgb * 0.0, vertexColor.a);
}
