package com.cmc.repaso.entidades;

public class Validacion {
	private double monto;
	private boolean retorno;
	
	public void ValidarMonto(double monto){
		this.monto = monto;
		if(monto > 0) {
			this.retorno = true;
			System.out.println("el monto es "+ monto+"is true ");
			
		}else{
			this.retorno = false;
			System.out.println("el monto es "+ monto+"is false ");
			
		}
		

	}
	
	
	public double getMonto() {
		return monto;
	}


	public void setMonto(double monto) {
		this.monto = monto;
	}


	public boolean isRetorno() {
		return retorno;
	}


	public void setRetorno(boolean retorno) {
		this.retorno = retorno;
	}


	

}
