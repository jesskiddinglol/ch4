

public class methodDIST { 
public static double dist(double x1, double y1, double x2, double y2) {
    double diffx = x2-x1;
    double diffy = y2-y1;
    double ans = Math.sqrt(diffx*diffx + diffy*diffy);
    // or double ans = Math.sqrt(Math.pow(diffx, 2) + Math.pow(diffy, 2);
    
    return ans;
}
}