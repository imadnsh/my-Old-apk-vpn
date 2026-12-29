.class public final LUv;
.super LXr;
.source "SourceFile"


# static fields
.field public static final c:LUv;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, LUv;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, LXr;-><init>(I)V

    sput-object v0, LUv;->c:LUv;

    return-void
.end method
