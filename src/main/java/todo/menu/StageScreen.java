package todo.menu;

import com.badlogic.gdx.Screen;
import com.badlogic.gdx.scenes.scene2d.Stage;

/**
 * This interface adds a method to return the {@link Stage} of the
 * {@link Screen}
 */
public interface StageScreen extends Screen {
    /**
     * @return the {@link Stage} for this {@link Screen}
     */
    public Stage getStage();
}
