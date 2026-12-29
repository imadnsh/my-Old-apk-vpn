.class public interface abstract LFX0;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final h9:LW81;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, LW81;

    const/16 v1, 0x1c

    invoke-direct {v0, v1}, LW81;-><init>(I)V

    sput-object v0, LFX0;->h9:LW81;

    return-void
.end method


# virtual methods
.method public abstract c()J
.end method

.method public abstract e()J
.end method

.method public abstract next()Z
.end method
