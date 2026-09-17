class BrowserHistory {
        BrowserHistoryStorage homePage = null;
    BrowserHistoryStorage currentPage = null;

    public BrowserHistory(String homepage) {
        this.homePage = new BrowserHistoryStorage(homepage);
        this.homePage.back = this.homePage;
        this.homePage.forward = null;
        this.currentPage = this.homePage;
    }
    
    public void visit(String url) {
         BrowserHistoryStorage newNode = new BrowserHistoryStorage(url);
        if (currentPage.forward == null) {
            BrowserHistoryStorage backNode = currentPage;
            newNode.back = backNode;
            backNode.forward = newNode;
        } else {
            currentPage.forward = newNode;
            newNode.back = currentPage;
        }
        currentPage = newNode;
    }
    
    public String back(int steps) {
         while (steps > 0 && currentPage.back!=currentPage)  {
            currentPage = currentPage.back;
            steps--;
        }
        return currentPage.url;
    }
    
    public String forward(int steps) {
         while (steps > 0 && currentPage.forward != null) {
            currentPage = currentPage.forward;
            steps--;
        }
        return currentPage.url;
    }
}

class BrowserHistoryStorage {
    BrowserHistoryStorage back;
    String url;
    BrowserHistoryStorage forward;

    BrowserHistoryStorage(String url) {
        this.url = url;
        this.back = null;
        this.forward = null;
    }
}


/**
 * Your BrowserHistory object will be instantiated and called as such:
 * BrowserHistory obj = new BrowserHistory(homepage);
 * obj.visit(url);
 * String param_2 = obj.back(steps);
 * String param_3 = obj.forward(steps);
 */