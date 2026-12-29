.class public final LSZ;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LOw2;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, LOw2;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    invoke-static {}, LOZ;->d()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-virtual {v0}, LOw2;->p()Ld02;

    move-result-object v1

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    :goto_0
    iput-object v1, v0, LOw2;->a:Ljava/lang/Object;

    sput-object v0, LSZ;->a:LOw2;

    return-void
.end method
