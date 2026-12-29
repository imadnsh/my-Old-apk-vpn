.class public final Lwz0;
.super Landroid/os/Binder;
.source "SourceFile"

# interfaces
.implements LUm0;


# instance fields
.field public final a:Lut;

.field public final synthetic b:LTe;


# direct methods
.method public constructor <init>(LTe;Lut;)V
    .locals 0

    iput-object p1, p0, Lwz0;->b:LTe;

    invoke-direct {p0}, Landroid/os/Binder;-><init>()V

    sget-object p1, LUm0;->c9:Ljava/lang/String;

    invoke-virtual {p0, p0, p1}, Landroid/os/Binder;->attachInterface(Landroid/os/IInterface;Ljava/lang/String;)V

    iput-object p2, p0, Lwz0;->a:Lut;

    return-void
.end method


# virtual methods
.method public final asBinder()Landroid/os/IBinder;
    .locals 0

    return-object p0
.end method

.method public final onTransact(ILandroid/os/Parcel;Landroid/os/Parcel;I)Z
    .locals 5

    iget-object v0, p0, Lwz0;->b:LTe;

    iget-object v1, v0, LTe;->b:Ljava/lang/Object;

    check-cast v1, LwA0;

    sget-object v2, LUm0;->c9:Ljava/lang/String;

    const/4 v3, 0x1

    if-lt p1, v3, :cond_0

    const v4, 0xffffff

    if-gt p1, v4, :cond_0

    invoke-virtual {p2, v2}, Landroid/os/Parcel;->enforceInterface(Ljava/lang/String;)V

    :cond_0
    const v4, 0x5f4e5446

    if-ne p1, v4, :cond_1

    invoke-virtual {p3, v2}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    return v3

    :cond_1
    const/4 v2, 0x3

    iget-object v4, p0, Lwz0;->a:Lut;

    if-eq p1, v2, :cond_3

    const/4 v2, 0x4

    if-eq p1, v2, :cond_2

    invoke-super {p0, p1, p2, p3, p4}, Landroid/os/Binder;->onTransact(ILandroid/os/Parcel;Landroid/os/Parcel;I)Z

    move-result p1

    return p1

    :cond_2
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    move-result p1

    sget-object p4, Landroid/content/res/AssetFileDescriptor;->CREATOR:Landroid/os/Parcelable$Creator;

    invoke-virtual {p2, p4}, Landroid/os/Parcel;->readTypedObject(Landroid/os/Parcelable$Creator;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Landroid/content/res/AssetFileDescriptor;

    invoke-static {p2}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {v0, v4}, LTe;->l(Lut;)V

    iget-object p4, v1, LwA0;->c:LCA0;

    iget-object p4, p4, LCA0;->h:Ljava/util/concurrent/ExecutorService;

    new-instance v0, LhB;

    const/4 v1, 0x4

    invoke-direct {v0, p0, p2, p1, v1}, LhB;-><init>(Ljava/lang/Object;Ljava/lang/Object;II)V

    invoke-interface {p4, v0}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    return v3

    :cond_3
    sget-object p1, Landroid/content/res/AssetFileDescriptor;->CREATOR:Landroid/os/Parcelable$Creator;

    invoke-virtual {p2, p1}, Landroid/os/Parcel;->readTypedObject(Landroid/os/Parcelable$Creator;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroid/content/res/AssetFileDescriptor;

    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {v0, v4}, LTe;->l(Lut;)V

    iget-object p2, v1, LwA0;->c:LCA0;

    iget-object p2, p2, LCA0;->h:Ljava/util/concurrent/ExecutorService;

    new-instance p4, LYN;

    const/16 v0, 0x14

    invoke-direct {p4, v0, p0, p1}, LYN;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-interface {p2, p4}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    return v3
.end method
