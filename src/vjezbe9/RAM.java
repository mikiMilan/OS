package vjezbe9;

import java.util.ArrayList;

public class RAM {

    private final int frameCount;
    private final ArrayList<Frame> frames;

    public RAM(int frameCount) {
        this.frameCount = frameCount;
        this.frames = new ArrayList<Frame>();
        for (int i = 0; i < frameCount; i++) {
            frames.add(new Frame(i));
        }
    }


    public int getFrameCount() {
        return frameCount;
    }

    public boolean isPageInRAM(int pageNumber) {
        for (Frame frame : frames) {
            if(frame.getPage() != null && frame.getPage().getPageNumber()==pageNumber)
                return true;
        }
        return false;
    }

    public Frame getFrameForPage(int pageNumber) {
        for (Frame frame : frames) {
            if(frame.getPage() != null && frame.getPage().getPageNumber()==pageNumber)
                return frame;
        }
        return null;
    }

    public Frame getEmptyFrame(){
        for (Frame frame : frames) {
            if(frame.getPage() == null)
                return frame;
        }
        return null;
    }

    public Frame getLRUFrame(){
        Frame lruFrame = null;
        long lruTime = Long.MAX_VALUE;

        for (Frame frame : frames) {
            if(frame.getPage() != null) {
                long loadTime = frame.getPage().getLastUsedTime();
                if (loadTime < lruTime) {
                    lruTime = loadTime;
                    lruFrame = frame;
                }
            }
        }
        return lruFrame;
    }

    public void loadPageIntoFrame(Page page) {
        Frame f = getEmptyFrame();
        if (f == null){
            f = getLRUFrame();
            System.out.println("Brisemo stranicu: " + f.getPage().getPageNumber());
        }
        f.setPage(page);
        System.out.println("Dodajemo stranicu: " + f.getPage().getPageNumber());
    }

    public void printFrames(){
        System.out.println("RAM: ");
        for (Frame frame : frames) {
            if(frame.getPage() != null)
                System.out.println("Frame " + frame.getFrameId() + ":" + frame.getPage());
            else
                System.out.println("Frame " + frame.getFrameId() + ": EMPTY");
        }
    }


}
