#extension GL_OES_EGL_image_external : require
precision highp float;
varying vec2 uv;
uniform samplerExternalOES clip;
uniform mat4 videoMatrix;
uniform float water,brightness,zoom,shade;
void main(){
    vec2 lens=(uv-.5)/zoom+.5;
    vec2 pixel=(videoMatrix*vec4(lens,0.,1.)).xy;
    vec3 c=texture2D(clip,pixel).rgb;
    // The water is saturated blue. Keep the red and green detail in translucent bells.
    float blue=max(0.,c.b-max(c.r,c.g));
    float light=smoothstep(.16,.99,c.b);
    vec3 graded=c;
    if (water<.5){
        graded=vec3(c.r*1.12,c.g*.99,c.b-.96*blue)+vec3(.003,.009,.03)*light;
    } else if (water<1.5){
        graded=c+blue*vec3(-.018,.32,-.49);
    } else if (water<2.5){
        // Lift the blue channel continuously so transparent edges do not turn black.
        float tint=blue/(.22+blue);
        vec3 sky=vec3(.46,.78,.97)*tint;
        graded=c+sky*(1.-c)-vec3(0.,0.,blue*.2);
        graded+=vec3(.2,.15,.08)*smoothstep(.08,.38,c.r)*(1.-c.r);
    }
    vec2 center=uv*2.-1.;
    float edge=1.-shade*smoothstep(.25,1.95,dot(center,center));
    gl_FragColor=vec4(graded*brightness*edge,1.);
}
