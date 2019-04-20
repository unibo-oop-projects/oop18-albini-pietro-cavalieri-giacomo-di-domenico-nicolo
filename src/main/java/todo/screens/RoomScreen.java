package todo.screens;

import java.util.function.Consumer;

import com.badlogic.gdx.Screen;

import todo.drawables.Drawable;
import todo.drawables.level.ui.ProgramUI;
import todo.drawables.level.ui.dialogs.DialogResponse;
import todo.drawables.level.ui.dialogs.GameDialogImpl;
import todo.drawables.level.ui.playback.PlaybackControls;
import todo.entities.Entity;

public interface RoomScreen extends Screen {
    ProgramUI getProgramUI();

    PlaybackControls getPlaybackControls();

    Drawable<? extends Entity> getDrawableOf(Entity entity);

    void reloadRoom();

    void addEntities(Entity... entities);

    void removeEntity(Entity entity);

    void showDialog(String text, Consumer<DialogResponse> onButtonPress, GameDialogImpl.ButtonColor color,
            DialogResponse... allowedResponses);

    void showLevelDescription();
}
