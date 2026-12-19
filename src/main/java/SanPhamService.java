import java.util.ArrayList;
import java.util.List;

public class SanPhamService {
    private List<SanPham> ds = new ArrayList<>();
    public boolean them(SanPham sp){
        if (ds==null){throw new IllegalArgumentException("...");}
        if (sp.getMa()==null||sp.getMa().trim().isEmpty()){
            throw new IllegalArgumentException("...");
        }
        if (sp.getSoLuong()<1||sp.getSoLuong()>200){
            throw new IllegalArgumentException("...");
        }
        for (SanPham Item:ds){
            if (Item.getMa().equals(sp.getMa())){
                throw new IllegalArgumentException("Trung");
            }
        }
        ds.add(sp);
        return true;
    }
}
