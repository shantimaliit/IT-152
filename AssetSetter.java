package animate;
import object.OBJ_Chest;
import object.OBJ_Door;
import object.OBJ_Key;
import entity.NPC_OldMan;
import object.OBJ_Boots;

public class AssetSetter {
	
    GamePanel gp;

    // Constructor to initialize AssetSetter with a GamePanel instance
    public AssetSetter(GamePanel gp) {
        this.gp = gp;
    }

    // Method to set objects in the game world
    public void setObject() {
    	
    	
        // Creating key objects and setting their initial positions
        gp.obj[0] = new OBJ_Key(gp);
        gp.obj[0].worldX = 23 * gp.tileSize;
        gp.obj[0].worldY = 7 * gp.tileSize;
        
        gp.obj[1] = new OBJ_Key(gp);
        gp.obj[1].worldX = 23 * gp.tileSize;
        gp.obj[1].worldY = 40 * gp.tileSize;
        
        gp.obj[2] = new OBJ_Key(gp);
        gp.obj[2].worldX = 37 * gp.tileSize;
        gp.obj[2].worldY = 7 * gp.tileSize;
        
        // Creating door objects and setting their initial positions
        gp.obj[3] = new OBJ_Door(gp);
        gp.obj[3].worldX = 10 * gp.tileSize;
        gp.obj[3].worldY = 11 * gp.tileSize;
        
        gp.obj[4] = new OBJ_Door(gp);
        gp.obj[4].worldX = 8 * gp.tileSize;
        gp.obj[4].worldY = 28 * gp.tileSize;
        
        gp.obj[5] = new OBJ_Door(gp);
        gp.obj[5].worldX = 12 * gp.tileSize;
        gp.obj[5].worldY = 22 * gp.tileSize;
        
        // Creating chest object and setting its initial position
        gp.obj[6] = new OBJ_Chest(gp);
        gp.obj[6].worldX = 10 * gp.tileSize;
        gp.obj[6].worldY = 7 * gp.tileSize;
        
        // Creating boots object and setting its initial position
        gp.obj[7] = new OBJ_Boots(gp);
        gp.obj[7].worldX = 37 * gp.tileSize;
        gp.obj[7].worldY = 42 * gp.tileSize;
    }
    
    // Method to set NPC (Non-Player Character) in the game world
    public void setNPC() {

        // Guard 1 patrolling near key 1
        gp.npc[0] = new NPC_OldMan(gp);  // gem tile
        gp.npc[0].worldX = gp.tileSize * 22;    // 1 tile left to avoid wall
        gp.npc[0].worldY = gp.tileSize * 6;     // 1 tile up

        // Guard 2 patrolling near key 2
        gp.npc[1] = new NPC_OldMan(gp );
        gp.npc[1].worldX = gp.tileSize * 22;
        gp.npc[1].worldY = gp.tileSize * 41;    // 1 tile below

        // Guard 3 patrolling near key 3
        gp.npc[2] = new NPC_OldMan(gp );
        gp.npc[2].worldX = gp.tileSize * 36;    // 1 tile left
        gp.npc[2].worldY = gp.tileSize * 6;     // 1 tile up

        // Guard 4 center patrol (open area)
        gp.npc[3] = new NPC_OldMan(gp);
        gp.npc[3].worldX = gp.tileSize * 25;
        gp.npc[3].worldY = gp.tileSize * 23;    // just above center

    }


}
