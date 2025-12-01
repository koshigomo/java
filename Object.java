class Store {
    private Video _video;

    public void setVideo(Video v) {
        _video = v;
    }

    public void showVideo() {
        _video.showTitle();
    }
}

class Video {
    private String _title;
    private int _count;

    public Video(String title) {
        _title = title;
    }

    public String getTitle() {
        return _title;
    }

    public void setTitle(String s) {
        _title = s;
    }

    public int getCount() {
        return _count;
    }

    public void setCount(int c) {
        _count = c;
    }

    public void showTitle() {
        String title = getTitle();
        System.out.println(title);
    }

}

class Test {
    public static void main(String[] args) {
        Store s = new Store();
        Video v1 = new Video("ロードオブザリング");
        s.setVideo(v1);
        s.showVideo();
    }
}