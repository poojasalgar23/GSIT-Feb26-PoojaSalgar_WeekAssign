package weeklyassignment;


	
	class  Book {
		String title;
		String Author;
		static String libraryName;
		Book (String title,String Author){
			this.title= title;
			this.Author= Author;
		}
		void display () {
			System.out.println("title  "+title);
			System.out.println("Author  "+Author);
			
		}
		void getDescription() {
			
			System.out.println("This is a physical book.");
		}
		
		
	}
	class Ebook extends Book {
		String filesize;
		Ebook(String title, String Author, String filesize) {
			super(title, Author);
			 this.filesize = filesize;
		
		}
			void display () {
				super.display();
				System.out.println("filesize " +filesize ) ;
	
			}

			void getDescription() {
				
				System.out.println("This is a Electronic  book.");
			}
			static void showLibrary() {
				System.out.println("This is a Library: City Library.");
			}
	}
	
	public class Assignment117April {
	public static void main(String[] args) {
		Ebook ebbok= new Ebook(" Atomic Habits"," James Clear","5MB");
		ebbok.display();
		ebbok.showLibrary();

		Book book=new Book(" Atomic Habits"," James Clear");
		book.getDescription();
		ebbok.getDescription();
	
	}

}
