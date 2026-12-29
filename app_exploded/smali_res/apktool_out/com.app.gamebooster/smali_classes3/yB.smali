.class public abstract LyB;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LwB;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    sget-object v0, LAb;->A:LAb;

    new-instance v1, LwB;

    const/4 v2, 0x0

    const v3, -0x43764c14

    invoke-direct {v1, v0, v2, v3}, LwB;-><init>(Ljava/lang/Object;ZI)V

    sput-object v1, LyB;->a:LwB;

    return-void
.end method
