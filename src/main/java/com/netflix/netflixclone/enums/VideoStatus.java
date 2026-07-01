package com.netflix.netflixclone.enums;

/**
 * Tracks the video processing lifecycle status.
 * <p>
 * FLOW:
 * PENDING -> UPLOADED -> ENCODING -> ENCODED -> READY
 *                                 -> FAILED
 */
public enum VideoStatus {
    PENDING, // movie added but not uploaded yet
    UPLOADED, // raw video uploaded to S3, waiting for encoding
    ENCODING, // FFMPEG encoding in progress
    ENCODED, // encoding completed, waiting for HLS packaging
    READY, // HLS playlist generated and ready for streaming
    FAILED // Encoding or packaging failed
}
