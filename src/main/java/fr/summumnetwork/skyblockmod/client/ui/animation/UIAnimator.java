package fr.summumnetwork.skyblockmod.client.ui.animation;

import aurelienribon.tweenengine.Timeline;
import aurelienribon.tweenengine.Tween;
import aurelienribon.tweenengine.TweenManager;
import com.google.common.collect.Lists;
import fr.summumnetwork.skyblockmod.client.ui.UINode;

import java.util.List;

public class UIAnimator {

    static {
        Tween.registerAccessor(UINode.class, new UIAnimatedNodeAccessor());
    }

    private final float speed;

    private TweenManager tweenManager;
    private Timeline timeline;
    private long lastUpdate;
    private UIAnimator parent;

    public UIAnimator(UIAnimator parent) {
        this(parent.getSpeed());

        this.parent = parent;
    }

    public UIAnimator(float speed) {
        this.speed = speed;
        this.tweenManager = new TweenManager();

        this.clear();
    }

    public UIAnimator sequence() {
        this.timeline = Timeline.createSequence();
        return this;
    }

    public UIAnimator parallel() {
        this.timeline = Timeline.createParallel();
        return this;
    }

    public UIAnimator attachSequence() {
        if (this.timeline == null) throw new NullPointerException("Sequence cannot be null");

        final UIAnimator animator = new UIAnimator(this);
        animator.setTimeline(this.timeline.beginSequence());

        return animator;
    }

    public UIAnimator attachParallel() {
        if (this.timeline == null) throw new NullPointerException("Sequence cannot be null");

        final UIAnimator animator = new UIAnimator(this);
        animator.setTimeline(this.timeline.beginParallel());

        return animator;
    }

    public UIAnimator build() {
        if (this.timeline == null) throw new NullPointerException("Sequence cannot be null");

        this.timeline.build();

        return this;
    }

    public UIAnimator end() {
        if (this.parent == null) throw new NullPointerException("Cannot end a nested timeline");
        if (this.timeline == null) throw new NullPointerException("Sequence cannot be null");

        this.timeline.end();

        return this.parent;
    }

    public UIAnimator push(Tween tween) {
        if (this.timeline == null) throw new NullPointerException("Sequence cannot be null");

        this.timeline.push(tween);
        return this;
    }

    public UIAnimator repeat(int count, float delay) {
        if (this.timeline == null) throw new NullPointerException("Sequence cannot be null");

        this.timeline.repeat(count, delay);
        return this;
    }

    public UIAnimator delay(float delay) {
        if (this.timeline == null) throw new NullPointerException("Sequence cannot be null");

        this.timeline.delay(delay);
        return this;
    }

    public UIAnimator start() {
        if (this.timeline == null) throw new NullPointerException("Sequence cannot be null");

        this.lastUpdate = System.currentTimeMillis();
        this.timeline.start(this.tweenManager);

        return this;
    }

    public void clear() {
        this.tweenManager.killAll();
        this.timeline = null;
        this.lastUpdate = System.currentTimeMillis();
    }

    public void update() {
        final long now = System.currentTimeMillis();
        final float delta =  (now - this.lastUpdate) * this.speed;

        this.tweenManager.update(delta);

        this.lastUpdate = now;
    }

    public void setTweenManager(TweenManager tweenManager) {
        this.tweenManager = tweenManager;
    }

    public void setTimeline(Timeline timeline) {
        this.timeline = timeline;
    }

    public float getSpeed() {
        return speed;
    }
}
