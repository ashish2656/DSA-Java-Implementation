class UrlNode {
    String url;
    UrlNode next;
    UrlNode prev;

    // Constructor to initialize node with the URL
    UrlNode(String url) {
        this.url = url;
        this.next = null;
        this.prev = null;
    }
}

class Browser {
    private UrlNode currUrl;

    // Constructor to initialize the browser history with the current page
    Browser(String currPage) {
        this.currUrl = new UrlNode(currPage);
    }

    // Method to delete the next URL in the history
    private void deleteNextUrl(UrlNode currUrl) {
        UrlNode nextNode = currUrl.next;
        if (nextNode != null) {
            currUrl.next = nextNode.next;
            if (currUrl.next != null) {
                currUrl.next.prev = currUrl;
            }
            nextNode.next = null;
            nextNode.prev = null;
            nextNode.url = null;
        }
    }

    // Method to visit a new URL
    public void visit(String url) {
        while (currUrl.next != null) {
            deleteNextUrl(currUrl);
        }
        UrlNode nextPage = new UrlNode(url);
        nextPage.prev = currUrl;
        currUrl.next = nextPage;
        currUrl = nextPage;
    }

    // Method to go back "steps" number of steps in the history
    public String back(int steps) {
        for (int i = 0; i < steps; i++) {
            if (currUrl.prev == null) {
                break;
            }
            currUrl = currUrl.prev;
        }
        return currUrl.url;
    }

    // Method to go forward "steps" number of steps in the history
    public String forward(int steps) {
        for (int i = 0; i < steps; i++) {
            if (currUrl.next == null) {
                break;
            }
            currUrl = currUrl.next;
        }
        return currUrl.url;
    }

    public static void main(String[] args) {
        Browser obj = new Browser("https://www.google.com/");
        String[] functions = {
                "visit", "visit", "visit",
                "back", "forward", "visit",
                "back", "forward", "back"};
        Object[] links = {
                "https://web.whatsapp.com/",
                "https://www.facebook.com/",
                "https://www.youtube.com/", 2, 3,
                "https://www.google.com/", 1, 100, 2};

        for (int i = 0; i < functions.length; i++) {
            String function = functions[i];
            Object link = links[i];
            switch (function) {
                case "visit":
                    obj.visit((String) link);
                    break;
                case "back":
                    String backUrl = obj.back((int) link);
                    System.out.println(backUrl);
                    break;
                case "forward":
                    String forwardUrl = obj.forward((int) link);
                    System.out.println(forwardUrl);
                    break;
            }
        }
    }
}
