class Largest{
	public static void main(String str[]){
		int[] nums = {23, 42,14,5,25,57,36};
		int largest = 0;
		for(int i = 0;i<nums.length;i++){
			if(nums[i] > largest){
				largest = nums[i];
			}
		}
		System.out.println("Largest number is " + largest);
	}
}