/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package interfaces;

import Model.Sprite;

/**
 *
 * @author ahmed
 */
public interface GameActions{
/*
*@return created game object
*/
public Sprite createGameObject(int behaviour);
/*
* update moving objects locations*/
public void updateObjectsLocations(Sprite c);
/*
* it is used to slice fruits located in your swiping region
This method can take your swiping region as parameters (they
depend on how you calculate it).
*/
public void sliceObjects(double x,double y, Sprite obj);
}