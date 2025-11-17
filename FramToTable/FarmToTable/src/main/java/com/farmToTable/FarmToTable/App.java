package com.farmToTable.FarmToTable;


import java.sql.Statement;

import java.util.ArrayList;
import java.util.List;

import java.util.Scanner;

import com.farmToTable.consumer.ConsumerGetViewDataImp;
import com.farmToTable.consumer.ConsumerVeiwImpl;
import com.farmToTable.consumer.IConsumerGetViewData;
import com.farmToTable.consumer.IConsumerView;
import com.farmToTable.farmer.FarmerGetViewDataImpl;
import com.farmToTable.farmer.FarmerOperationsImpl;
import com.farmToTable.farmer.FarmerViewImpl;
import com.farmToTable.farmer.IFarmerGetViewData;
import com.farmToTable.farmer.IFarmerOperations;
import com.farmToTable.farmer.IFarmerView;



import com.farmToTable.retailer.ImakeOrder;
import com.farmToTable.retailer.IretailerGetViewData;
import com.farmToTable.retailer.IretailerView;

import com.farmToTable.retailer.MakeOrder;


import com.farmToTable.retailer.RetailerGetViewDataImpl;
import com.farmToTable.retailer.RetailerViewImpl;
import com.farmToTable.utilities.AuthUsers;
import com.farmToTable.utilities.IAuthUsers;
import com.farmToTable.utilities.IRegisterUsers;
import com.farmToTable.utilities.RegisterUsersImpl;
import com.farmToTable.utilities.SingletonConnection;
import com.farmToTable.models.DeliveryJoinOrders;

import com.farmToTable.models.Orders;

import com.farmToTable.models.Produce;
import com.farmToTable.models.Role;

import com.farmToTable.models.Users;


public class App 
{
	
	
    public static void main( String[] args )
    {
    	try {
    		 		//preparing for data and view
			
			SingletonConnection sConn = SingletonConnection.getInstance();
						
			IConsumerView iCV= new ConsumerVeiwImpl();
			IConsumerGetViewData iGVD = new ConsumerGetViewDataImp();
			
			IretailerView iRV =new RetailerViewImpl();
			IretailerGetViewData iRGVD = new RetailerGetViewDataImpl();
			
			IFarmerView iFV = new FarmerViewImpl();
			IFarmerGetViewData iFGVD = new FarmerGetViewDataImpl();
			
			try {
			//testing the Connection
			Statement stm=sConn.getConnection().createStatement();
			
			}catch(Exception e) {
				System.out.println("Not Connected");
				return;
			}
			
			System.out.println("Connected");
			
			Scanner input = new Scanner(System.in);
			String in;
			
			
			System.out.println("------------------------------");
			System.out.println("  Welcome to Fram To Table");
			System.out.println("------------------------------");
			System.out.println("Enter Portal");
			System.out.println("1. Farmer");
			System.out.println("2. Retailer");
			System.out.println("3. Cosumer");
			System.out.println("X to exit");
			in = input.nextLine();
			
			while(!in.equals("X")) {
				
				if(in.equals("1")) {
					
					
					System.out.println("----------------------------------");
					System.out.println("          Welcome Farmer");
					System.out.println("----------------------------------");
					System.out.println("1. Login");
					System.out.println("2. Register");
					System.out.println("X to exit");
					
					String farmerInput = input.nextLine();
					
					while(!farmerInput.equals("X")) {
						
						
 
						if(farmerInput.equals("1")) {
							Users Farmerusers=null;
							
							try {
								System.out.println("----------------------------------");
								System.out.println(" Welcome To Farmer Login");
								System.out.println("----------------------------------");
							
								System.out.println("Enter User Name");
								String username = input.nextLine();
								System.out.println("Enter Password");
								String password = input.nextLine();
							
								//authenticating user
								IAuthUsers auth = new AuthUsers();
								
								Farmerusers = auth.doAuthUsers(sConn, username, password, Role.FARMER);
								
							}catch(Exception e) {
								System.out.println("\n Invalid Input");
								
								System.out.println("----------------------------------");
								System.out.println("          Welcome Farmer");
								System.out.println("----------------------------------");
								System.out.println("1. Login");
								System.out.println("2. Register");
								System.out.println("X to exit");
								
								farmerInput = input.nextLine();
								continue;
							}
							if(Farmerusers != null) {
								System.out.println("User Found");
								
								//displaying welcome screen and getting farmers data and displaying it in the view
								//and getting user input from display
								
								List<Produce> produceList = iFGVD.getViewData(sConn,Farmerusers.getUser_id());
								
								
								
								System.out.println("-----------------------------");
								System.out.println("Welcome Farmer "+Farmerusers.getUsername() +"");
								System.out.println("-----------------------------");
								iFV.getView(produceList);
								System.out.println("Enter Selection");
								System.out.println("1. Add Produce");
								System.out.println("2. Edit Produce");
								System.out.println("3. Delete Produce");
								System.out.println("Enter X to Logout");
								String farmerView = input.nextLine();
								
								IFarmerOperations iFOs = new FarmerOperationsImpl();
								
								while(!farmerView.equals("X")) {
									
									if(farmerView.equals("1")) {
										//getting add produce information
										
										String produceName=null;
										double price=0;
										long quantity=0;
										String deliveryOps=null;
										
										try {
											System.out.println("Enter produce name");
											produceName =input.nextLine();
											System.out.println("Enter price");
											price =Double.parseDouble(input.nextLine()) ;
											System.out.println("Enter quantity");
											quantity = Long.parseLong(input.nextLine());
											System.out.println("Enter delivery options");
											deliveryOps = input.nextLine();
											
											//performing add produce operation
											iFOs.addProduce(sConn, produceName, price, quantity, deliveryOps, Farmerusers.getUser_id());
											
										}catch(Exception e) {
											System.out.println("\nInvalid Data\n");
											
											System.out.println("-----------------------------");
											System.out.println("Welcome Farmer "+Farmerusers.getUsername() +"");
											System.out.println("-----------------------------");
											iFV.getView(produceList);
											System.out.println("Enter Selection");
											System.out.println("1. Add Produce");
											System.out.println("2. Edit Produce");
											System.out.println("3. Delete Produce");
											System.out.println("Enter X to Logout");
											farmerView = input.nextLine();
											
											continue;
										}
										
										
												
									}else if(farmerView.equals("2")) {
										//getting Update information
										int produceNo=0;
										String produceName=null;
										double price=0;
										long quantity=0;
										String deliveryOps=null;
										
										try {
											System.out.println("Enter Produce No.");
											produceNo = Integer.parseInt(input.nextLine());
											System.out.println("Update produce name");
											produceName =input.nextLine();
											System.out.println("Update price");
											price = Double.parseDouble(input.nextLine());;
											System.out.println("Update quantity");
											quantity = Long.parseLong(input.nextLine());
											System.out.println("Update delivery options");
											deliveryOps = input.nextLine();
											
											//performing update operation
											iFOs.editProduce(sConn, produceNo, produceName, price, quantity, deliveryOps, Farmerusers.getUser_id());
											
											
										}catch(Exception e) {
											System.out.println("\nInvalid Data\n");
											
											System.out.println("-----------------------------");
											System.out.println("Welcome Farmer "+Farmerusers.getUsername() +"");
											System.out.println("-----------------------------");
											iFV.getView(produceList);
											System.out.println("Enter Selection");
											System.out.println("1. Add Produce");
											System.out.println("2. Edit Produce");
											System.out.println("3. Delete Produce");
											System.out.println("Enter X to Logout");
											farmerView = input.nextLine();
											
											continue;
										}
										

									}else if(farmerView.equals("3")) {
										int produce_no=0;
										try {
											// getting delete info
											System.out.println("Enter produce No.");
											produce_no= Integer.parseInt(input.nextLine());
											
											//performing delete operation
											iFOs.deleteProduce(sConn, produce_no, Farmerusers.getUser_id());
											
										}catch(Exception e) {
											System.out.println("\nInvalid Data\n");
											
											System.out.println("-----------------------------");
											System.out.println("Welcome Farmer "+Farmerusers.getUsername() +"");
											System.out.println("-----------------------------");
											iFV.getView(produceList);
											System.out.println("Enter Selection");
											System.out.println("1. Add Produce");
											System.out.println("2. Edit Produce");
											System.out.println("3. Delete Produce");
											System.out.println("Enter X to Logout");
											farmerView = input.nextLine();
											
											continue;
										}
										
									}									
									else {
										System.out.println("Invalid Option");
									}
									
									//displaying welcome screen and getting farmers data and displaying it in the view
									//and getting user input from display
									
									produceList =iFGVD.getViewData(sConn,Farmerusers.getUser_id());
								
									System.out.println("-----------------------------");
									System.out.println("Welcome Farmer "+Farmerusers.getUsername() +"");
									System.out.println("-----------------------------");
									iFV.getView(produceList);
									System.out.println("Enter Selection");
									System.out.println("1. Add Produce");
									System.out.println("2. Edit Produce");
									System.out.println("3. Delete Produce");
									System.out.println("Enter X to Logout");
									
									farmerView = input.nextLine();
									
								}
								
								
							}
							else {
								System.out.println("Invaild credentials");
							}
							
							
						}else if(farmerInput.equals("2")) {
							//getting farmer registration data
							
							try {
							System.out.println("----------------------------------");
							System.out.println(" Welcome To Farmer Registration");
							System.out.println("----------------------------------");
							System.out.println("Enter User Name");
							String username = input.nextLine();
							System.out.println("Enter Password");
							String password = input.nextLine();
							System.out.println("Enter Email");
							String email = input.nextLine();
							System.out.println("Enter Contact Info");
							String contact_info = input.nextLine();
							
							//performing registration operation
							
							IRegisterUsers iRF = new RegisterUsersImpl();
							iRF.registerUsers(sConn, username, password, email, contact_info, Role.FARMER);
							}catch(Exception e) {
								System.out.println("\nInvalid Data\n");
								
								System.out.println("----------------------------------");
								System.out.println("          Welcome Farmer");
								System.out.println("----------------------------------");
								System.out.println("1. Login");
								System.out.println("2. Register");
								System.out.println("X to exit");
								
								farmerInput = input.nextLine();
								continue;
							}
														
						}
						else {
							System.out.println("Invalid input");
						}
						
						
						System.out.println("----------------------------------");
						System.out.println("          Welcome Farmer");
						System.out.println("----------------------------------");
						System.out.println("1. Login");
						System.out.println("2. Register");
						System.out.println("X to exit");
							
						farmerInput = input.nextLine();
						
					}
					
				}
				else if(in.equals("2")) {
					
					System.out.println("----------------------------------");
					System.out.println("          Welcome Retailer");
					System.out.println("----------------------------------");
					System.out.println("1. Login");
					System.out.println("2. Register");
					System.out.println("X to exit");
					
					String retailerInput  = input.nextLine();
					
					while(!retailerInput .equals("X")) {
						
						if(retailerInput.equals("1")) {
							//getting retailer login info
							
							Users retailerUsers=null;
							try {
							System.out.println("----------------------------------");
							System.out.println(" Welcome To Retailer Login");
							System.out.println("----------------------------------");
						
							System.out.println("Enter User Name");
							String username = input.nextLine();
							System.out.println("Enter Password");
							String password = input.nextLine();
							
							//performing authentication
							IAuthUsers auth = new AuthUsers();
							
							retailerUsers = auth.doAuthUsers(sConn, username, password, Role.RETAILER);
							
							}catch(Exception e) {
								
								System.out.println("\n Invalid Input");
								
								System.out.println("----------------------------------");
								System.out.println("          Welcome Retailer");
								System.out.println("----------------------------------");
								System.out.println("1. Login");
								System.out.println("2. Register");
								System.out.println("X to exit");
								
								retailerInput = input.nextLine();
								continue;
								
							}
							if(retailerUsers != null) {
								System.out.println("User Found");
								//getting retailer display information
						
								List<Produce> produceList = new ArrayList<Produce>();
								List<Orders> orderList = new ArrayList<Orders>();
					
								
								iRGVD.getViewData(sConn, retailerUsers.getUser_id(), produceList, orderList);
								
								System.out.println("-----------------------------");
								System.out.println("Welcome Retailer "+retailerUsers.getUsername() +"");
								System.out.println("-----------------------------");
								iRV.getView(produceList, orderList);
								System.out.println("Enter Selection");
								System.out.println("1. Make Order");
								System.out.println("Enter X to Logout");
								String retailerView = input.nextLine();

								
								while(!retailerView.equals("X")) {
									
									if(retailerView.equals("1")) {
									//getting make order information
										try {
										System.out.println("Enter produce ID");
										int produceID= Integer.parseInt(input.nextLine());
										System.out.println("Enter Quantity");
										long quantity = Long.parseLong(input.nextLine());
										System.out.println("Enter Farmer ID");
										int farmerID = Integer.parseInt(input.nextLine());
										
										//performing make order operation
										ImakeOrder iMO = new MakeOrder();
										
										iMO.makeOrder(sConn, farmerID, retailerUsers.getUser_id(), produceID, quantity);
										}catch(Exception e) {
											System.out.println("\nInvaild Input\n");
											
											System.out.println("-----------------------------");
											System.out.println("Welcome Retailer "+retailerUsers.getUsername() +"");
											System.out.println("-----------------------------");
											iRV.getView(produceList, orderList);
											System.out.println("Enter Selection");
											System.out.println("1. Make Order");
											System.out.println("Enter X to Logout");
											retailerView = input.nextLine();
											
											continue;

										}


									}
									else {
										System.out.println("Invalid input");
									}
									//getting retailer display information and displaying it
									produceList = new ArrayList<Produce>();
									orderList = new ArrayList<Orders>();
									
									iRGVD.getViewData(sConn, retailerUsers.getUser_id(), produceList, orderList);
									
									System.out.println("-----------------------------");
									System.out.println("Welcome Retailer "+retailerUsers.getUsername() +"");
									System.out.println("-----------------------------");
									iRV.getView(produceList, orderList);
									System.out.println("Enter Selection");
									System.out.println("1. Make Order");
									System.out.println("Enter X to Logout");
									retailerView = input.nextLine();

								}
								
								
							}
							else {
								System.out.println("Invaild credentials");
							}
						}else if(retailerInput.equals("2")) {
							//getting retailer registration 
							try {
								System.out.println("-----------------------------------");
								System.out.println("Welcome To Retailer Registration");
								System.out.println("-----------------------------------");
								System.out.println("Enter User Name");
								String username = input.nextLine();
								System.out.println("Enter Password");
								String password = input.nextLine();
								System.out.println("Enter Email");
								String email = input.nextLine();
								System.out.println("Enter Contact Info");
								String contact_info = input.nextLine();
								
								//performing registration
								IRegisterUsers iRR = new RegisterUsersImpl();
								iRR.registerUsers(sConn, username, password, email, contact_info, Role.RETAILER);
								
							}catch(Exception e) {
								System.out.println("\nInvalid Data\n");
								
								System.out.println("----------------------------------");
								System.out.println("          Welcome Retailer");
								System.out.println("----------------------------------");
								System.out.println("1. Login");
								System.out.println("2. Register");
								System.out.println("X to exit");
								
								retailerInput = input.nextLine();
								continue;
							}
							
						}
						else {
							System.out.println("Invalid input");
						}
						
						System.out.println("----------------------------------");
						System.out.println("          Welcome Retailer");
						System.out.println("----------------------------------");
						System.out.println("1. Login");
						System.out.println("2. Register");
						System.out.println("X to exit");
						
						retailerInput  = input.nextLine();
						

					}
				}else if(in.equals("3")) {
					
					
					
					System.out.println("----------------------------------");
					System.out.println("          Welcome Consumer");
					System.out.println("----------------------------------");
					System.out.println("1. Login");
					System.out.println("2. Register");
					System.out.println("X to exit");
					
					String ConsumerInput  = input.nextLine();
					
					while(!ConsumerInput .equals("X")) {
					
						if(ConsumerInput.equals("1")){
							
						//getting log in details
							System.out.println("----------------------------------");
							System.out.println(" Welcome To Consumer Login");
							System.out.println("----------------------------------");
						
							System.out.println("Enter User Name");
							String username = input.nextLine();
							System.out.println("Enter Password");
							String password = input.nextLine();
							
							//performing login operation
							IAuthUsers auth = new AuthUsers();
							
							Users consumerUsers = auth.doAuthUsers(sConn, username, password, Role.CONSUMER);
							
							
							if(consumerUsers != null) {
								System.out.println("User Found");								
								
								try {
									//displaying consumer view
									List<DeliveryJoinOrders> deliveryJoinOrders= iGVD.getViewData(sConn);
										
									System.out.println("-----------------------------");
									System.out.println("Welcome Consumer "+consumerUsers.getUsername() +"");
									System.out.println("-----------------------------");
									iCV.getView(deliveryJoinOrders);
									System.out.println("Press anything and or Enter To refresh");
									System.out.println("Enter X to Logout");
									ConsumerInput = input.nextLine();
								
									while(!ConsumerInput.equals("X")) {
															
										//displaying consumer view
										deliveryJoinOrders= iGVD.getViewData(sConn);
										
										
										System.out.println("-----------------------------");
										System.out.println("Welcome Consumer "+consumerUsers.getUsername() +"");
										System.out.println("-----------------------------");
										iCV.getView(deliveryJoinOrders);
										System.out.println("Press anything and or Enter To refresh");
										System.out.println("Enter X to Logout");
										ConsumerInput = input.nextLine();
									}
								}catch(Exception e) {
									System.out.println("\nInvalid Data");
									
									System.out.println("----------------------------------");
									System.out.println("          Welcome Consumer");
									System.out.println("----------------------------------");
									System.out.println("1. Login");
									System.out.println("2. Register");
									System.out.println("X to exit");
									
									ConsumerInput  = input.nextLine();
									
									continue;
								}
								
							}
							else {
								System.out.println("Invalid credentials");
							}
							
						}else if(ConsumerInput.equals("2")) {
							//getting consumer
							
							System.out.println("-----------------------------------");
							System.out.println("Welcome To Consumer Registeration");
							System.out.println("-----------------------------------");
							System.out.println("Enter User Name");
							String username = input.nextLine();
							System.out.println("Enter Password");
							String password = input.nextLine();
							System.out.println("Enter Email");
							String email = input.nextLine();
							System.out.println("Enter Contact Info");
							String contact_info = input.nextLine();
														
							IRegisterUsers iRC = new RegisterUsersImpl();
							iRC.registerUsers(sConn, username, password, email, contact_info, Role.CONSUMER);
							
						}						
						else {
							System.out.println("Invild input");
						}
						
						
						System.out.println("----------------------------------");
						System.out.println("          Welcome Consumer");
						System.out.println("----------------------------------");
						System.out.println("1. Login");
						System.out.println("2. Register");
						System.out.println("X to exit");
						
						ConsumerInput  = input.nextLine();
						
					}
					
					
					
					
					
					
					
				}else {
					System.out.println("invalid input");
				}
				
			
				System.out.println("------------------------------");
				System.out.println("  Welcome to Fram To Table");
				System.out.println("------------------------------");
				System.out.println("Enter Portal");
				System.out.println("1. Farmer");
				System.out.println("2. Retailer");
				System.out.println("3. Cosumer");
				System.out.println("X to exit");
				in = input.nextLine();
				
			}
			
			
		System.out.println("Thanks for Using Farm To Table");	

			
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		    }
}
