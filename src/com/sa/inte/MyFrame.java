package com.sa.inte;

import java.awt.Container;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;
import java.util.Vector;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JOptionPane;

public class MyFrame extends JFrame {
	public MyFrame() {
		JComboBox<Object> comb=null;
		int[] arr1= {21222,21,3,544,87};
		String[] arr2= {"Long Notebook","Short Notebook","Ruled Notebook","Square ruled notebook","Double Ruled notebook"};
		Vector<NoteBooks> lb=new Vector<NoteBooks>();
		for(int i=0;i<arr1.length;i++) {
			lb.add(new NoteBooks(arr1[i],arr2[i]));
		}
		JButton button=new JButton();
		button.setActionCommand("Click");
		comb=new JComboBox<Object>(lb.toArray());
//		button.addActionListener(new ActionListener() {
//			@Override
//			public void actionPerformed(ActionEvent e) {
//				JOptionPane.showMessageDialog(null, e.getActionCommand());
//			}
//		});
		//Built in functional interface
		ActionListener act=(e)->{
			JOptionPane.showMessageDialog(null,e.getActionCommand() );
		};
		button.addActionListener(act);
		button.setText("Click Me");
		comb.addActionListener((e)->{
			JOptionPane.showMessageDialog(null,"selected "+e.getActionCommand());
		});
		Container cont=getContentPane();
		cont.add(comb);
		cont.add(button);
	}
}
