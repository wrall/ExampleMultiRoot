package frc.robot;

import edu.wpi.first.wpilibj.TimedRobot;

/**
 * Robot wraps CoreRobot to allow for the basic autonomous/teleop and switching logic to be shared between
 * Robot and Fauxbot (and whatever may come after).
 * 
 * The FRC Robot VM is designed to call the functions corresponding to each mode, as described in the TimedRobot
 * documentation. If you change the name of this class or the package, you must also update the Main class that
 * references it.
 */
public class Robot extends TimedRobot
{
    public Robot()
    {
    }

    /**
     * Robot-wide initialization code should go here.
     * This default Robot-wide initialization code will be called when
     * the robot is first powered on. It will be called exactly 1 time.
     */
    @Override
    public void robotInit()
    {
        if (Constants.COMPETITION_ROBOT)
        {
            System.out.println("Competition Robot Code");
        }
        else
        {
            System.out.println("Practice Robot Code");
        }
    }

    /**
     * Initialization code for disabled mode should go here.
     * This code will be called each time the robot enters disabled mode.
     */
    @Override
    public void disabledInit()
    {
        System.out.println("Robot disabledInit");
    }

    /**
     * Initialization code for autonomous mode should go here.
     * This code will be called each time the robot enters autonomous mode.
     */
    @Override
    public void autonomousInit()
    {
        System.out.println("Robot autonomousInit");
    }

    /**
     * Initialization code for teleop mode should go here.
     * This code will be called each time the robot enters teleop mode.
     */
    @Override
    public void teleopInit()
    {
        System.out.println("Robot teleopInit");
    }

    /**
     * Initialization code for test mode should go here.
     * This code will be called each time the robot enters test mode.
     */
    @Override
    public void testInit()
    {
        System.out.println("Robot testInit");
    }

    /**
     * Initialization code for simulation mode should go here.
     * This code will be called each time the robot enters simulation mode.
     */
    @Override
    public void simulationInit()
    {
        System.out.println("Robot simulationInit");
    }

    /**
     * Periodic code for disabled mode should go here.
     * This code will be called periodically at a regular rate while the robot is in disabled mode.
     */
    @Override
    public void disabledPeriodic()
    {
    }

    /**
     * Periodic code for autonomous mode should go here.
     * This code will be called periodically at a regular rate while the robot is in autonomous mode.
     */
    @Override
    public void autonomousPeriodic()
    {
    }

    /**
     * Periodic code for teleop mode should go here.
     * This code will be called periodically at a regular rate while the robot is in teleop mode.
     */
    @Override
    public void teleopPeriodic()
    {
    }

    /**
     * Periodic code for test mode should go here.
     * This code will be called periodically at a regular rate while the robot is in test mode.
     */
    @Override
    public void testPeriodic()
    {
    }

    /**
     * Periodic code for simulation mode should go here.
     * This code will be called periodically at a regular rate while the robot is in simulation mode.
     */
    @Override
    public void simulationPeriodic()
    {
    }
}
