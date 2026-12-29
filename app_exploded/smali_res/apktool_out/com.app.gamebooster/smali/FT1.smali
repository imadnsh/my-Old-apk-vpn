.class public final LFT1;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LQc1;

.field public static final b:Ltd1;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, LQc1;

    const/4 v1, 0x6

    invoke-direct {v0, v1}, LQc1;-><init>(I)V

    sput-object v0, LFT1;->a:LQc1;

    new-instance v0, Ltd1;

    invoke-direct {v0, v1}, Ltd1;-><init>(I)V

    sput-object v0, LFT1;->b:Ltd1;

    return-void
.end method
