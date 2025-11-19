package GenericUtility;

import java.awt.*;
import java.io.File;
import java.io.IOException;

import org.monte.media.Format;
import org.monte.screenrecorder.ScreenRecorder;

public class SpecializedScreenRecorder extends ScreenRecorder {
    private String name;

    public SpecializedScreenRecorder(GraphicsConfiguration cfg, Rectangle captureArea,
                                     Format fileFormat, Format screenFormat, Format mouseFormat,
                                     Format audioFormat, File movieFolder, String name) throws IOException, AWTException {
        super(cfg, captureArea, fileFormat, screenFormat, mouseFormat, audioFormat, movieFolder);
        this.name = name;
    }

    @Override
    protected File createMovieFile(Format fileFormat) throws IOException {
        if (!movieFolder.exists()) {
            movieFolder.mkdirs(); // Create the folder if not exists
        }
        File movieFile = new File(movieFolder, name + ".avi");
        System.out.println("Creating movie file: " + movieFile.getAbsolutePath());
        return movieFile;
    }
}