/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package interfaces;

/**
 *
 * @author ahmed
 */
public interface GameObject{
/**
*@return the type of game object
*/
public String getObjectType();
/*
*@return X location of game object
*/
public double getXlocation();
/*
*@return Y location of game object
*/
public double getYlocation();
/*
*@return velocity at which game object is thrown
*/
public double getInitialVelocity();
/*
*@return whether the object is sliced or not
*/
public Boolean isSliced();
/*
*@return whether the object is dropped off the screen or not
*/
public Boolean hasMovedOffScreen();
/*
*it is used to slice the object
*/
}