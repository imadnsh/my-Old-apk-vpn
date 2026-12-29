.class public final LtM;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ltq1;


# static fields
.field public static final a:Lib;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lib;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, Lib;-><init>(I)V

    sput-object v0, LtM;->a:Lib;

    return-void
.end method


# virtual methods
.method public final bridge synthetic a(Ljava/lang/Object;)Z
    .locals 0

    check-cast p1, Ljava/nio/ByteBuffer;

    const/4 p1, 0x1

    return p1
.end method

.method public final b()Ljava/lang/Object;
    .locals 1

    sget-object v0, LtM;->a:Lib;

    invoke-virtual {v0}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/nio/ByteBuffer;

    return-object v0
.end method
