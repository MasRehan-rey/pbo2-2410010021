package id.ac.uniska.pbo2.siperpus.view;
import id.ac.uniska.pbo2.siperpus.util.Format; import java.awt.Component; import javax.swing.*; import javax.swing.table.DefaultTableCellRenderer;
public class RupiahRenderer extends DefaultTableCellRenderer { @Override public Component getTableCellRendererComponent(JTable t,Object v,boolean s,boolean f,int r,int c){super.getTableCellRendererComponent(t,v,s,f,r,c);setHorizontalAlignment(SwingConstants.RIGHT);setText(v instanceof Number n?Format.rupiah(n.longValue()):"");return this;} }
