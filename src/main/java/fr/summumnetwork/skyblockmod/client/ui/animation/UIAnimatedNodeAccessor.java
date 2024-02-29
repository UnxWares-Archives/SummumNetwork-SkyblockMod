package fr.summumnetwork.skyblockmod.client.ui.animation;

import aurelienribon.tweenengine.TweenAccessor;
import fr.summumnetwork.skyblockmod.client.ui.UINode;

public class UIAnimatedNodeAccessor implements TweenAccessor<UINode> {

    @Override
    public int getValues(UINode target, int tweenType, float[] returnValues) {
        switch (tweenType) {
            case UIAnimationType.POSITION_X:
                returnValues[0] = (float) target.getX();
                return 1;
            case UIAnimationType.POSITION_Y:
                returnValues[0] = (float) target.getY();
                return 1;
            case UIAnimationType.POSITION_XY:
                returnValues[0] = (float) target.getX();
                returnValues[1] = (float) target.getY();
                return 2;
            default: return -1;
        }
    }

    @Override
    public void setValues(UINode target, int tweenType, float[] newValues) {
        switch (tweenType) {
            case UIAnimationType.POSITION_X:
                target.setX(newValues[0]);
                break;
            case UIAnimationType.POSITION_Y:
                target.setY(newValues[0]);
                break;
            case UIAnimationType.POSITION_XY:
                target.setX(newValues[0]);
                target.setY(newValues[1]);
                break;
        }
    }
}
