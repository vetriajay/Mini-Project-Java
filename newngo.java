import java.util.*;
import java.util.ArrayList;
class Donor
{
    int donor_id;
    String donor_name;
    long donor_no;
    Donor(int d_id,String d_n,long d_no)
    {
        donor_id=d_id;
        donor_name=d_n;
        donor_no=d_no;
    }
    void display()                  //Donor's display method....
    {
        System.out.println("   "+donor_id+"              "+donor_name+"              "+donor_no);
    }
}
class Donation
{
    int donation_id,donor_id,camp_id;
    double amount;
    Donation(int do_id,int d_id,int c_id,double amt)
    {
        donation_id=do_id;
        donor_id=d_id;
        camp_id=c_id;
        amount=amt;
    }
    void display()                          //Donation's display method.....
    {
        System.out.println("        "+donation_id+"                  "+donor_id+"               "+camp_id+"              "+amount);
    }
    void remain_display(String amt_used,String remain_amt,String totalremstr)              //Used and remaining amount's display method
    {
        System.out.println("		     "+amount+"                  "+amt_used+"                "+remain_amt+"               "+totalremstr);
    }
}
class Campaign
{
    int camp_id;
    String camp_name,purpose;
    Campaign(int c_id,String c_name,String pur)
    {
        camp_id=c_id;
        camp_name=c_name;
        purpose=pur;
    }
    void display()                      //campaign's display method......
    {
        System.out.println("   "+camp_id+"              "+camp_name+"          "+purpose);
    }
}
class newngo
{
    public static void main(String args[])
    {
        int donor_id,donation_id,camp_id,choice=0;
	    String donor_name,camp_name,d_no;
        long donor_no=0;
	    double amount,amt_used,remain_amt,totalrem=0;
        Scanner s=new Scanner(System.in);
        ArrayList<Donor> donor_obj=new ArrayList<>();
        ArrayList<Donation> donation_obj=new ArrayList<>();
        ArrayList<Campaign> campaign_obj=new ArrayList<>();
        donor_obj.add(new Donor(1,"Shri",2895745597L));
        donor_obj.add(new Donor(2,"Vetri",2347389483L));
        donation_obj.add(new Donation(1,1,101,30000));
        donation_obj.add(new Donation(2,2,102,40000));
        campaign_obj.add(new Campaign(101,"Health care","Medical help"));
        campaign_obj.add(new Campaign(102,"Winter Drive","Free Vacination"));
        do
        {
            
            //Displaying the menu

            System.out.println("------------------------Menu List-----------------------");
            System.out.println("1) To add Donor");
            System.out.println("2) To add Donation");
            System.out.println("3) To add Campaign");
            System.out.println("4) To modify donor name or contact");
            System.out.println("5) To modify donation amount");
            System.out.println("6) To modify campaign name or purpose");
            System.out.println("7) To delete donor");
            System.out.println("8) To delete donation");
            System.out.println("9) To delete campaign");
            System.out.println("10) To display Donor list");
            System.out.println("11) To dsiplay Donation list");
            System.out.println("12) To display Campaign list");            
            System.out.println("13) To display the amount used");
            System.out.println("14) Exit"); 
            System.out.print("Enter the choice: ");
            try
            {
                choice=s.nextInt();
                switch(choice)
                {

                    //To Add donor...
                    case 1:
                        int count=0,sub_count=0;
                        System.out.println("------------------------Adding Donor-----------------------");
                        System.out.print("Enter the Donor ID: ");
                        donor_id=s.nextInt();
                        s.nextLine();
                        System.out.print("Enter the Donor name: ");
                        donor_name=s.nextLine();
                        System.out.print("Enter the Donor's contact number: ");
                        d_no=s.nextLine();
                        if(d_no.length()==10)
                        {
                            donor_no=Long.parseLong(d_no);
                            for (int i=0;i<donor_obj.size();i++)
                            {
                                if (donor_obj.get(i).donor_id==donor_id)
                                {
                                    count++;
                                }
                            }
                            if(count>0)
                            {
                                System.out.println("Donor id already used....!");
                            }
                            else
                            {
                                donor_obj.add(new Donor(donor_id,donor_name,donor_no));
                                System.out.println();
                            }
                        }
                        else
                        {
                            System.out.println("Contact number is invalid....");
                        }
                        break;

                        //To add Donation....
                    case 2:
                        count=0;
                        sub_count=0;
                        System.out.println("------------------------Adding Donation-----------------------");   
                        System.out.print("Enter the Donation ID: ");
                        donation_id=s.nextInt();
                        System.out.print("Enter the Campaign ID: ");
                        camp_id=s.nextInt();
                        System.out.print("Enter the Amount: ");
                        amount=s.nextDouble();
                        System.out.print("Enter the Donor ID: ");
                        donor_id=s.nextInt();
                        for (int i=0;i<donation_obj.size();i++)
                        {
                            if (donation_obj.get(i).donation_id==donation_id || donation_obj.get(i).camp_id==camp_id)
                            {
                                System.out.println("Donation id / Campaign id already used....!");
                                count++;
                                sub_count++;
                                break;
                            }
                        }
                        if(count==0)
                        {
                            for (int i=0;i<donor_obj.size();i++)
                            {
                                if (donor_obj.get(i).donor_id==donor_id)
                                {
                                    donation_obj.add(new Donation(donation_id,donor_id,camp_id,amount));
                                    sub_count++;
                                }
                            }
                        }
                        count=0;
                        if(sub_count==0)
                        {
                            System.out.println("No such Donor found....!");
                        }
                        System.out.println();
                        break;

                        //To add campaign....
                    case 3:
                        count=0;
                        System.out.println("------------------------Adding Campaign-----------------------");
                        System.out.print("Enter the Campaign ID: ");
                        camp_id=s.nextInt();
                        s.nextLine();
                        System.out.print("Enter the Campaign Name: ");
                        camp_name=s.nextLine();
                        System.out.print("Enter the Purpose: ");
                        String pur=s.nextLine();
                        for (int i=0;i<donation_obj.size();i++)
                        {
                            if (donation_obj.get(i).camp_id==camp_id)
                            {
                                campaign_obj.add(new Campaign(camp_id,camp_name,pur));
                                count++;
                            }
                        }
                        if(count==0)
                        {
                            System.out.println("No such Campaign found....!");
                        }
                            System.out.println();
                        break;

                        //To modify donor name or contact....
                    case 4:
                        System.out.println("------------------------Updating Donor's Name or Contact Number-----------------------");
                        System.out.print("Enter the Donor ID: ");
                        donor_id=s.nextInt();
                        System.out.print("Enter what you want to change: (1) Name / 2) Contact number): ");
                        int ch=s.nextInt();
                        int index=-1;
                        for (int i=0;i<donor_obj.size();i++)
                        {
                            if (donor_obj.get(i).donor_id==donor_id) 
                            {
                                index=i;
                                break;  
                            }
                        }
                        if(index==-1)
                        {
                            System.out.println("No such donor found");
                        }
                        else
                        {
                            if(ch==1)
                            {
                                System.out.print("Enter the Name: ");
                                s.nextLine();
                                String rename_donor_name=s.nextLine();
                                donor_obj.get(index).donor_name=rename_donor_name;
                            }
                            else if(ch==2)
                            {
                                System.out.print("Enter the contact number: ");
                                long rename_donor_no=s.nextLong();
                                donor_obj.get(index).donor_no=rename_donor_no;
                            }
                            else
                            {
                                System.out.println("Invalid option...!");
                            }
                            System.out.println();
                            break;
                        }

                        //To modify donation amount....
                    case 5:
                        System.out.println("------------------------Updating Donation Amount-----------------------");
                        System.out.print("Enter the Donation ID: ");
                        donation_id=s.nextInt();
                        index=-1;
                        for(int i=0;i<donation_obj.size();i++)
                        {
                            if(donation_obj.get(i).donation_id==donation_id)
                            {
                                index=i;
                                break;
                            }
                        }
                        if(index==-1)
                        {
                            System.out.println("Donation not found");
                        }
                        else
                        {
                            System.out.print("Enter the amount: ");
                            amount=s.nextDouble();
                            donation_obj.get(index).amount=amount;
                        }
                        System.out.println();
                        break;

                        //To modify campaign name or purpose....
                    case 6:
                        System.out.println("------------------------Updating Compaign.s Name or Purpose-----------------------");
                        System.out.print("Enter the Campaign ID: ");
                        camp_id=s.nextInt();
                        index=-1;
                        for (int i=0;i<campaign_obj.size();i++)
                        {
                            if (campaign_obj.get(i).camp_id==camp_id) 
                            {
                                index=i;
                                break;  
                            }
                        }
                        if(index==-1)
                        {
                            System.out.println("No such donor found");
                        }
                        else
                        {
                            System.out.print("Enter what you want to change: (1) Name / 2) Purpose): ");
                            ch=s.nextInt();
                            if(ch==1)
                            {
                                System.out.print("Enter the Name: ");
                                s.nextLine();
                                String rename_camp_name=s.nextLine();
                                campaign_obj.get(index).camp_name=rename_camp_name;
                            }
                            else if(ch==2)
                            {
                                System.out.print("Enter the purpose: ");
                                s.nextLine();
                                String rename_pur=s.nextLine();
                                campaign_obj.get(index).purpose=rename_pur;
                            }
                            else
                            {
                                System.out.println("Invalid option...!");
                            }
                        }
                        
                        System.out.println();
                        break;

                        //To delete Donor.....
                    case 7:
                        System.out.println("------------------------Deleting Donor-----------------------");
                        System.out.print("Enter the Donor ID: ");
                        donor_id=s.nextInt();
                        index=-1;
                        for (int i=0;i<donor_obj.size();i++)
                        {
                            if (donor_obj.get(i).donor_id==donor_id) 
                            {
                                index=i;
                                break;  
                            }
                        }
                        if(index==-1)
                        {
                            System.out.println("There is no such Donor...!");
                        }
                        else
                        {
                            donor_obj.remove(index);
                            donation_obj.remove(index);
                        }
                        System.out.println();
                        break;

                        //To delete donation.....
                    case 8:
                        System.out.println("------------------------Deleting Donation-----------------------");
                        System.out.print("Enter the Donation ID: ");
                        donation_id=s.nextInt();
                        index=-1;
                        for (int i=0;i<donation_obj.size();i++)
                        {
                            if (donation_obj.get(i).donation_id==donation_id) 
                            {
                                index=i;
                                break;  
                            }
                        }
                        if(index==-1)
                        {
                            System.out.println("There is no such Donation...!");
                        }
                        else
                        {
                            donation_obj.remove(index);
                            campaign_obj.remove(index);
                        }
                        System.out.println();
                        break;

                        //To delete campaign.....
                    case 9:
                        System.out.println("------------------------Deleting Comapign-----------------------");
                        System.out.print("Enter the Campaign ID: ");
                        camp_id=s.nextInt();
                        index=-1;
                        for (int i=0;i<campaign_obj.size();i++)
                        {
                            if (campaign_obj.get(i).camp_id==camp_id) 
                            {
                                index=i;
                                break;
                            }
                        }
                        if(index==-1)
                        {
                            System.out.println("There is no such Campaign...!");
                        }
                        else
                        {
                            campaign_obj.remove(index);
                            donation_obj.remove(index);
                        }
                        System.out.println();
                        break;

                        //To display donor's list....
                    case 10:
                        System.out.println();
                        System.out.println("------------------------Donor's List-----------------------");
                        System.out.println("Donor ID        Donaor Name         Contact No");
                        System.out.println("-----------------------------------------------------------");
                        for(int i=0;i<donor_obj.size();i++)
                        {
                            Donor d=donor_obj.get(i);
                            d.display();
                        }
                        System.out.println();
                        break;
                        //To display donation's list......
                    case 11:
                        System.out.println();
                        System.out.println("------------------------Donation's List-----------------------");
                        System.out.println("Donation Id         Donor ID        Campaign ID         Amount");
                        System.out.println("--------------------------------------------------------------");
                        for(int i=0;i<donation_obj.size();i++)
                        {
                            Donation d=donation_obj.get(i);
                            d.display();
                        }
                        System.out.println();
                        break;

                        //To display campaign's list.....
                    case 12:
                        System.out.println();
                        System.out.println("------------------------Campaign's List-----------------------");
                        System.out.println("Campaign ID         Campaign Name       Purpose");
                        System.out.println("--------------------------------------------------------------");
                        for(int i=0;i<campaign_obj.size();i++)
                        {
                            Campaign d=campaign_obj.get(i);
                            d.display();
                        }
                        System.out.println();
                        break;

                        //To display the used and remaining amount....
                    case 13:
                        System.out.println("--------------------------------------------------------Used & Remaining amount's List-----------------------------------------------------------------");
                        System.out.println("Donar Id         Donor Name        Compaign Name        Total Amount  	        Used_Amount     	    Remaining amount         Total Remaining amount");
                        System.out.println("-------------------------------------------------------------------------------------------------------------------------------------------------------");
                        
						for(int i=0;i<donation_obj.size();i++)
                        {
						
							for(int j=0;j<donation_obj.size();j++)
							{
								amt_used=donation_obj.get(i).amount-(Math.random() * 1000);
								remain_amt=donation_obj.get(i).amount-amt_used;
								totalrem += remain_amt;
								
								String usedStr = String.format("%.2f", amt_used);
								String remainStr = String.format("%.2f", remain_amt);
								String totalremstr = String.format("%.2f", totalrem);
								Donation d=donation_obj.get(i);
								System.out.print(donor_obj.get(i).donor_id+"              	"+donor_obj.get(i).donor_name+"          	"+campaign_obj.get(j).camp_name);
								d.remain_display(usedStr,remainStr,totalremstr);
							}
						}
                        break;
                    case 14:
                        break;
                    default:
                        System.out.println("Enter the valid choice....!");
                }
            }
            catch(InputMismatchException e1)
            {
                System.out.println("Enter numbers only....!");
                s.nextLine();
            }
            catch(Exception e)
            {
                System.out.println(e);
                s.nextLine();
            }
        }
        while(choice!=14);
    }
}