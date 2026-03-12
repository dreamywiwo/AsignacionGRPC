package itson.grpc.proto;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.58.0)",
    comments = "Source: tienda.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class TiendaServiceGrpc {

  private TiendaServiceGrpc() {}

  public static final java.lang.String SERVICE_NAME = "TiendaService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<itson.grpc.proto.SolicitudVacia,
      itson.grpc.proto.ListaProductos> getObtenerCatalogoMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ObtenerCatalogo",
      requestType = itson.grpc.proto.SolicitudVacia.class,
      responseType = itson.grpc.proto.ListaProductos.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<itson.grpc.proto.SolicitudVacia,
      itson.grpc.proto.ListaProductos> getObtenerCatalogoMethod() {
    io.grpc.MethodDescriptor<itson.grpc.proto.SolicitudVacia, itson.grpc.proto.ListaProductos> getObtenerCatalogoMethod;
    if ((getObtenerCatalogoMethod = TiendaServiceGrpc.getObtenerCatalogoMethod) == null) {
      synchronized (TiendaServiceGrpc.class) {
        if ((getObtenerCatalogoMethod = TiendaServiceGrpc.getObtenerCatalogoMethod) == null) {
          TiendaServiceGrpc.getObtenerCatalogoMethod = getObtenerCatalogoMethod =
              io.grpc.MethodDescriptor.<itson.grpc.proto.SolicitudVacia, itson.grpc.proto.ListaProductos>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ObtenerCatalogo"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  itson.grpc.proto.SolicitudVacia.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  itson.grpc.proto.ListaProductos.getDefaultInstance()))
              .setSchemaDescriptor(new TiendaServiceMethodDescriptorSupplier("ObtenerCatalogo"))
              .build();
        }
      }
    }
    return getObtenerCatalogoMethod;
  }

  private static volatile io.grpc.MethodDescriptor<itson.grpc.proto.CarritoProto,
      itson.grpc.proto.RespuestaOrden> getEnviarCarritoMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "EnviarCarrito",
      requestType = itson.grpc.proto.CarritoProto.class,
      responseType = itson.grpc.proto.RespuestaOrden.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<itson.grpc.proto.CarritoProto,
      itson.grpc.proto.RespuestaOrden> getEnviarCarritoMethod() {
    io.grpc.MethodDescriptor<itson.grpc.proto.CarritoProto, itson.grpc.proto.RespuestaOrden> getEnviarCarritoMethod;
    if ((getEnviarCarritoMethod = TiendaServiceGrpc.getEnviarCarritoMethod) == null) {
      synchronized (TiendaServiceGrpc.class) {
        if ((getEnviarCarritoMethod = TiendaServiceGrpc.getEnviarCarritoMethod) == null) {
          TiendaServiceGrpc.getEnviarCarritoMethod = getEnviarCarritoMethod =
              io.grpc.MethodDescriptor.<itson.grpc.proto.CarritoProto, itson.grpc.proto.RespuestaOrden>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "EnviarCarrito"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  itson.grpc.proto.CarritoProto.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  itson.grpc.proto.RespuestaOrden.getDefaultInstance()))
              .setSchemaDescriptor(new TiendaServiceMethodDescriptorSupplier("EnviarCarrito"))
              .build();
        }
      }
    }
    return getEnviarCarritoMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static TiendaServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<TiendaServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<TiendaServiceStub>() {
        @java.lang.Override
        public TiendaServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new TiendaServiceStub(channel, callOptions);
        }
      };
    return TiendaServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static TiendaServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<TiendaServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<TiendaServiceBlockingStub>() {
        @java.lang.Override
        public TiendaServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new TiendaServiceBlockingStub(channel, callOptions);
        }
      };
    return TiendaServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static TiendaServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<TiendaServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<TiendaServiceFutureStub>() {
        @java.lang.Override
        public TiendaServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new TiendaServiceFutureStub(channel, callOptions);
        }
      };
    return TiendaServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public interface AsyncService {

    /**
     * <pre>
     * Obtiene el catálogo de productos disponibles (sin considerar inventario)
     * </pre>
     */
    default void obtenerCatalogo(itson.grpc.proto.SolicitudVacia request,
        io.grpc.stub.StreamObserver<itson.grpc.proto.ListaProductos> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getObtenerCatalogoMethod(), responseObserver);
    }

    /**
     * <pre>
     * Envía un carrito y descuenta del inventario
     * </pre>
     */
    default void enviarCarrito(itson.grpc.proto.CarritoProto request,
        io.grpc.stub.StreamObserver<itson.grpc.proto.RespuestaOrden> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getEnviarCarritoMethod(), responseObserver);
    }
  }

  /**
   * Base class for the server implementation of the service TiendaService.
   */
  public static abstract class TiendaServiceImplBase
      implements io.grpc.BindableService, AsyncService {

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return TiendaServiceGrpc.bindService(this);
    }
  }

  /**
   * A stub to allow clients to do asynchronous rpc calls to service TiendaService.
   */
  public static final class TiendaServiceStub
      extends io.grpc.stub.AbstractAsyncStub<TiendaServiceStub> {
    private TiendaServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected TiendaServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new TiendaServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * Obtiene el catálogo de productos disponibles (sin considerar inventario)
     * </pre>
     */
    public void obtenerCatalogo(itson.grpc.proto.SolicitudVacia request,
        io.grpc.stub.StreamObserver<itson.grpc.proto.ListaProductos> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getObtenerCatalogoMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * Envía un carrito y descuenta del inventario
     * </pre>
     */
    public void enviarCarrito(itson.grpc.proto.CarritoProto request,
        io.grpc.stub.StreamObserver<itson.grpc.proto.RespuestaOrden> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getEnviarCarritoMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   * A stub to allow clients to do synchronous rpc calls to service TiendaService.
   */
  public static final class TiendaServiceBlockingStub
      extends io.grpc.stub.AbstractBlockingStub<TiendaServiceBlockingStub> {
    private TiendaServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected TiendaServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new TiendaServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * Obtiene el catálogo de productos disponibles (sin considerar inventario)
     * </pre>
     */
    public itson.grpc.proto.ListaProductos obtenerCatalogo(itson.grpc.proto.SolicitudVacia request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getObtenerCatalogoMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Envía un carrito y descuenta del inventario
     * </pre>
     */
    public itson.grpc.proto.RespuestaOrden enviarCarrito(itson.grpc.proto.CarritoProto request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getEnviarCarritoMethod(), getCallOptions(), request);
    }
  }

  /**
   * A stub to allow clients to do ListenableFuture-style rpc calls to service TiendaService.
   */
  public static final class TiendaServiceFutureStub
      extends io.grpc.stub.AbstractFutureStub<TiendaServiceFutureStub> {
    private TiendaServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected TiendaServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new TiendaServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * Obtiene el catálogo de productos disponibles (sin considerar inventario)
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<itson.grpc.proto.ListaProductos> obtenerCatalogo(
        itson.grpc.proto.SolicitudVacia request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getObtenerCatalogoMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * Envía un carrito y descuenta del inventario
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<itson.grpc.proto.RespuestaOrden> enviarCarrito(
        itson.grpc.proto.CarritoProto request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getEnviarCarritoMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_OBTENER_CATALOGO = 0;
  private static final int METHODID_ENVIAR_CARRITO = 1;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final AsyncService serviceImpl;
    private final int methodId;

    MethodHandlers(AsyncService serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_OBTENER_CATALOGO:
          serviceImpl.obtenerCatalogo((itson.grpc.proto.SolicitudVacia) request,
              (io.grpc.stub.StreamObserver<itson.grpc.proto.ListaProductos>) responseObserver);
          break;
        case METHODID_ENVIAR_CARRITO:
          serviceImpl.enviarCarrito((itson.grpc.proto.CarritoProto) request,
              (io.grpc.stub.StreamObserver<itson.grpc.proto.RespuestaOrden>) responseObserver);
          break;
        default:
          throw new AssertionError();
      }
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public io.grpc.stub.StreamObserver<Req> invoke(
        io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        default:
          throw new AssertionError();
      }
    }
  }

  public static final io.grpc.ServerServiceDefinition bindService(AsyncService service) {
    return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
        .addMethod(
          getObtenerCatalogoMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              itson.grpc.proto.SolicitudVacia,
              itson.grpc.proto.ListaProductos>(
                service, METHODID_OBTENER_CATALOGO)))
        .addMethod(
          getEnviarCarritoMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              itson.grpc.proto.CarritoProto,
              itson.grpc.proto.RespuestaOrden>(
                service, METHODID_ENVIAR_CARRITO)))
        .build();
  }

  private static abstract class TiendaServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    TiendaServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return itson.grpc.proto.Tienda.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("TiendaService");
    }
  }

  private static final class TiendaServiceFileDescriptorSupplier
      extends TiendaServiceBaseDescriptorSupplier {
    TiendaServiceFileDescriptorSupplier() {}
  }

  private static final class TiendaServiceMethodDescriptorSupplier
      extends TiendaServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final java.lang.String methodName;

    TiendaServiceMethodDescriptorSupplier(java.lang.String methodName) {
      this.methodName = methodName;
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.MethodDescriptor getMethodDescriptor() {
      return getServiceDescriptor().findMethodByName(methodName);
    }
  }

  private static volatile io.grpc.ServiceDescriptor serviceDescriptor;

  public static io.grpc.ServiceDescriptor getServiceDescriptor() {
    io.grpc.ServiceDescriptor result = serviceDescriptor;
    if (result == null) {
      synchronized (TiendaServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new TiendaServiceFileDescriptorSupplier())
              .addMethod(getObtenerCatalogoMethod())
              .addMethod(getEnviarCarritoMethod())
              .build();
        }
      }
    }
    return result;
  }
}
