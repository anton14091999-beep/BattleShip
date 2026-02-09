package Final;

public enum CellStatus {
    FREE("⬜"),
    SHIP("🛥"),
    HALO("🟦"),
    DAMAGED("🟥")
    ;
    private String icon;
    private CellStatus(String icon){
        this.icon = icon;
    }
    public String toString(){return icon;}
}
