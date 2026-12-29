.class public abstract LEB;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LwB;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    sget-object v0, LAb;->G:LAb;

    new-instance v1, LwB;

    const/4 v2, 0x0

    const v3, -0x68ded66e

    invoke-direct {v1, v0, v2, v3}, LwB;-><init>(Ljava/lang/Object;ZI)V

    sput-object v1, LEB;->a:LwB;

    return-void
.end method
