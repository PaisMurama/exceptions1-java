package model.entities;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.concurrent.TimeUnit;

import model.exceptions.DomainException;

public class Reservation {
	private Integer roomNumber;
	private Date checkIn;
	private Date checkOut;
	private static SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
	
	public Reservation(Integer roomNumber, Date checkIn, Date checkOut) throws DomainException {
	 if(!checkOut.after(checkIn))	
		{
			throw new DomainException("Check-out date must be after check-in date");		
		}
    
		this.roomNumber = roomNumber;
		this.checkIn = checkIn;
		this.checkOut = checkOut;
	}
	public Integer getRoomNumber() {
		return roomNumber;
	}
	public void setRoomNumber(Integer roomNumber) {
		this.roomNumber = roomNumber;
	}
	
	/*
	 * 
	 Removemos os metodos set dos campos Data,
	 para evitar que as datas sejam mudadas arbitrarimente
	 No projecto, é previsto um método para isso 
	 updateDate.
	 O metodo é que será responsavel por fazer essa actualização
	 
	 * 
	 * */
	
	
	public Date getCheckIn() {
		return checkIn;
	}
	
	public Date getCheckOut() {
		return checkOut;
	}
	
	/*
	 Vamos usar um macete para tal,
	 Que iremos calcular a diferença das datas
	 usando long que irá nós a dar  a diferença 
	 entre as datas.
	 
	 Como implementar?
	 1. Calcular a diferença entre as datas em Milliseconds;
	 2. Converter esse milisecconds para Dias.
	 Detalhe do ponto 2:
	 Para converter isso para a diff para dias
	 recorremos ao TimeUnit é um tipo enumerado complexo
	  que contem, algumas operções .
	 
	 
	 * 
	 * */
	public long duration()
	{
		long diff = checkOut.getTime() - checkIn.getTime();
		return TimeUnit.DAYS.convert(diff,TimeUnit.MILLISECONDS);
		
	}
	
    public void updteDates(Date checkIn,Date checkOut) throws DomainException
    {
    	Date now = new Date();
		
		if(checkIn.before(now)|| checkOut.before(now))
		{
			throw new DomainException( "Reservation dates for update must be future dates ");
		}
		
		 if(!checkOut.after(checkIn))	
		{
			throw new DomainException("Check-out date must be after check-in date");		
		}
    	
    	this.checkIn = checkIn;
    	this.checkOut = checkOut;
    	
 
    }
    
    @Override
    public String toString()
    {
    	return "Room"
    			+ roomNumber
    			+", check-in: "
    			+sdf.format(checkIn)
    			+", check-out: "
    			+sdf.format(checkOut)
    			+", "
    			+duration()
    			+" nights";
    			
    	
    }
	
	

}
