/*4. Cloud Storage Management
Scenario

An application stores files on different cloud platforms.

Requirements

Create an abstract class CloudStorage.

Abstract Methods

uploadFile()
downloadFile()

Concrete Method

showStorageInfo()

Create subclasses:

GoogleDriveStorage
DropboxStorage
OneDriveStorage

Each platform should have its own upload/download implementation.

Industry Relevance

Cloud applications often integrate with services such as Google Drive, Dropbox, and 
-Microsoft OneDrive.*/
package com.oops.abstraction.kodewala;

abstract class CloudStorage
{
	public abstract void uploadFile(String fileName);
	public abstract void downloadFile(String fileName);
	
	public void showStorageInfo()
	{
		System.out.println("Cloud Storage Service.");
	}
}

class GoogleDriveStorage extends CloudStorage
{

	

	@Override
	public void uploadFile(String fileName) 
	{
		
		System.out.println(fileName+" uploaded to Google Drive.");
	}

	@Override
	public void downloadFile(String fileName) 
	{
		System.out.println(fileName+" downloaded from Google Drive.");
	}
	
}
class DropboxStorage extends CloudStorage
{

	
	@Override
	public void uploadFile(String fileName) 
	{
		
		System.out.println(fileName+" uploaded to Dropbox..");
	}

	@Override
	public void downloadFile(String fileName) 
	{
		System.out.println(fileName+" downloaded from Dropbox.");
	}
	
	
}
class OneDriveStorage  extends CloudStorage
{

	@Override
	public void uploadFile(String fileName) 
	{
		
		System.out.println(fileName+" uploaded to OneDrive.");
	}

	@Override
	public void downloadFile(String fileName) 
	{
		System.out.println(fileName+" downloaded from OneDrive.");
	}
	
}
public class CloudStorageManagement {

	public static void main(String[] args) 
	{
		
		CloudStorage storage1=new  GoogleDriveStorage();
		CloudStorage storage2= new 	DropboxStorage();
		CloudStorage	storage3= new OneDriveStorage();
		storage1.uploadFile("Aman Aayush New Resume.pdf");
		storage1.downloadFile("Passport Size.jpg");
		System.out.println();
		storage2.uploadFile("DataSet.zip");
		storage2.downloadFile("DataSet.Zip");
		System.out.println();
		storage3.uploadFile("Assignment.docx");
		storage3.downloadFile("Assignment.docx");
	}

}
