package adapter;

import com.toedter.calendar.JDateChooser;
import java.text.SimpleDateFormat;

public class JDateChooserAdapter implements SelectorFecha {
    private final JDateChooser selector;
    
    public JDateChooserAdapter(JDateChooser selector) {
        this.selector = selector;
    }

    @Override
    public boolean tieneFecha() {
        return selector.getDate() != null;
    }

    @Override
    public String getFechaSql() {
        if (!tieneFecha()) return "";
        return new SimpleDateFormat("yyyy-MM-dd").format(selector.getDate());
    }
}
