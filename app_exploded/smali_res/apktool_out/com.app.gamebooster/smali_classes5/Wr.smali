.class public final LWr;
.super LXr;
.source "SourceFile"


# static fields
.field public static final c:LWr;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, LWr;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, LXr;-><init>(I)V

    sput-object v0, LWr;->c:LWr;

    return-void
.end method
