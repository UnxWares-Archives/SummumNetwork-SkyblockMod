#version 120

varying vec2 position;
varying vec2 texCoord;

uniform vec2 rectPosition;
uniform vec2 rectSize;
uniform float cornerRadius;
uniform int useTex = 0;
uniform sampler2D texture;
uniform vec4 color;

void main() {
    vec2 tl = (rectPosition + cornerRadius) - position;
    vec2 br = position - (rectPosition + rectSize - cornerRadius);

    vec2 dist = max(br, tl);
    float delta = length(max(vec2(0.0), dist)) - cornerRadius;
    float alpha = 1.0 - smoothstep(0.0, 1.0, delta);

    if (useTex == 0) {
        gl_FragColor = color * vec4(1.0, 1.0, 1.0, alpha);
    } else {
        gl_FragColor = texture2D(texture, texCoord) * vec4(1.0, 1.0, 1.0, alpha);
    }
}