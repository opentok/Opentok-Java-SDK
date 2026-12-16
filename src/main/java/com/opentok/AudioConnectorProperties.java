/**
 * OpenTok Java SDK
 * Copyright (C) 2026 Vonage.
 * http://www.tokbox.com
 *
 * Licensed under The MIT License (MIT). See LICENSE file for more information.
 */
package com.opentok;

import org.apache.commons.lang3.StringUtils;

import java.net.URI;
import java.util.*;

/**
 * Defines values for the <code>properties</code> parameter of the
 * {@link OpenTok#connectAudioStream(String, String, AudioConnectorProperties)} method.
 */
public class AudioConnectorProperties {
	private final URI uri;
	private final Collection<String> streams;
	private final Map<String, String> headers;
	private final Boolean bidirectional;
	private final SubscriptionMode subscriptionMode;

	/**
	 * The WebSocket URI to be used for the destination of the audio stream.
	 *
	 * @return A valid, non-null URI.
	 */
	public URI uri() {
		return uri;
	}

	/**
	 * (OPTIONAL)
	 * A collection of stream IDs for the OpenTok streams included in the WebSocket audio.
	 * If this collection is empty, all streams in the session will be included.
	 *
	 * @return An immutable collection of stream IDs, if present.
	 */
	public Collection<String> streams() {
		return streams;
	}

	/**
	 * Additional headers to include in the request body.
	 * NOTE: The maximum length is 512 bytes.
	 *
	 * @return An immutable map of additional properties, if present.
	 */
	public Map<String, String> headers() {
		return headers;
	}

	/**
	 * Whether the websocket is bidirectional.
	 *
	 * @return {@code true} when bidirectional audio is enabled, {@code false} when disabled,
	 * or {@code null} when the option was not specified.
	 */
	public Boolean bidirectional() {
		return bidirectional;
	}

	/**
	 * Controls which streams the websocket subscribes to. {@code selected} subscribes to the streams in the
	 * request, {@code all} subscribes to every stream and ignores the streams collection, and {@code none}
	 * subscribes to no streams. With {@code selected}, a missing or empty streams collection behaves like
	 * {@code none}; {@code none} requires a bidirectional connection. If omitted, the API uses the legacy
	 * streams behavior.
	 *
	 * @return The configured subscription mode, if specified.
	 */
	public SubscriptionMode subscriptionMode() {
		return subscriptionMode;
	}

	/**
	 * Returns the name of the JSON object for the connection request body.
	 *
	 * @return "websocket".
	 */
	public String type() {
		return "websocket";
	}

	protected AudioConnectorProperties(Builder builder) {
		this.uri = Objects.requireNonNull(builder.uri);
		this.streams = builder.streams.isEmpty() ? null : Collections.unmodifiableCollection(builder.streams);
		this.headers = builder.headers.isEmpty() ? null : Collections.unmodifiableMap(builder.headers);
		this.bidirectional = builder.bidirectional;
		this.subscriptionMode = builder.subscriptionMode;
	}

	/**
	 * Intermediary stateful object used to construct {@link AudioConnectorProperties}.
	 */
	public static class Builder {
		private final URI uri;
		private final Collection<String> streams = new ArrayList<>();
		private final Map<String, String> headers = new HashMap<>();
		private Boolean bidirectional;
		private SubscriptionMode subscriptionMode;

		/**
		 * Constructor for the AudioConnectorProperties.Builder, using a URI to
		 * define the WebSocket URI.
		 *
		 * @param uri The publicly reachable WebSocket URI to be used for the destination
		 * of the audio stream.
		 */
		public Builder(URI uri) {
			this.uri = uri;
		}

		/**
		 * Constructor for the AudioConnectorProperties.Builder, using a string to
		 * define the WebSocket URI.
		 *
		 * @param uri The publicly reachable WebSocket URI to be used for the destination of
		 * the audio stream, as a string (such as "wss://example.com/ws-endpoint").
		 */
		public Builder(String uri) {
			this(URI.create(uri));
		}

		/**
		 * Adds an OpenTok stream (with the corresponding stream ID) to include in the WebSocket audio.
		 * If the AudioConnectorProperties includes no streams, all streams in the session
		 * will be included.
		 *
		 * @param stream The stream ID.
		 *
		 * @return This builder with the additional stream ID.
		 */
		public Builder addStream(String stream) {
			if (StringUtils.isBlank(stream)) {
				throw new IllegalArgumentException("Stream ID cannot be blank");
			}
			streams.add(stream);
			return this;
		}

		/**
		 * Adds OpenTok streams (with the corresponding stream IDs) to include in the WebSocket audio.
		 * If the AudioConnectorProperties includes no streams, all streams in the session
		 * will be included.
		 *
		 * @param streams The stream IDs to add.
		 *
		 * @return This builder with the additional stream IDs.
		 */
		public Builder addStreams(String... streams) {
			return addStreams(Arrays.asList(streams));
		}

		/**
		 * Adds OpenTok streams (with the corresponding stream IDs) to include in the WebSocket audio.
		 * If the AudioConnectorProperties includes no streams, all streams in the session
		 * will be included.
		 *
		 * @param streams The collection of stream IDs to add.
		 *
		 * @return This builder with the additional stream IDs.
		 */
		public Builder addStreams(Collection<String> streams) {
			this.streams.addAll(Objects.requireNonNull(streams));
			return this;
		}

		/**
		 * Puts all entries of the map into the headers parameter. The headers will
		 * be sent to your WebSocket server with each message.
		 *
		 * @param headers The map of header key-value pairs to append.
		 *
		 * @return This builder with the specified headers included.
		 */
		public Builder addHeaders(Map<String, String> headers) {
			this.headers.putAll(Objects.requireNonNull(headers));
			return this;
		}

		/**
		 * Adds a header entry to this object's headers property. The header will
		 * be sent to your WebSocket server with each message.
		 *
		 * @param key Header key.
		 * @param value Header value.
		 *
		 * @return This builder with the additional header property.
		 */
		public Builder addHeader(String key, String value) {
			if (StringUtils.isBlank(key)) {
				throw new IllegalArgumentException("Property key cannot be blank");
			}
			headers.put(key, value);
			return this;
		}

		/**
		 * Sets whether audio can be sent from the WebSocket to the session.
		 *
		 * @param bidirectional Whether to enable bidirectional audio.
		 *
		 * @return This builder with the bidirectional audio setting.
		 */
		public Builder bidirectional(boolean bidirectional) {
			this.bidirectional = bidirectional;
			return this;
		}

		/**
		 * Sets which streams are subscribed to by the WebSocket audio connection.
		 *
		 * @param subscriptionMode The subscription mode to use.
		 *
		 * @return This builder with the subscription mode setting.
		 */
		public Builder subscriptionMode(SubscriptionMode subscriptionMode) {
			this.subscriptionMode = Objects.requireNonNull(subscriptionMode);
			return this;
		}

		/**
		 * Builds the AudioConnectorProperties object.
		 *
		 * @return The constructed {@link AudioConnectorProperties} object.
		 */
		public AudioConnectorProperties build() {
			return new AudioConnectorProperties(this);
		}
	}

}
