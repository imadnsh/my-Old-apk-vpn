.class public final LY0;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final c:LY0;


# instance fields
.field public volatile a:Ljava/lang/Thread;

.field public volatile b:LY0;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, LY0;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, LY0;->c:LY0;

    return-void
.end method

.method public constructor <init>()V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    sget-object v0, La1;->f:LH02;

    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    move-result-object v1

    invoke-virtual {v0, p0, v1}, LH02;->P(LY0;Ljava/lang/Thread;)V

    return-void
.end method
