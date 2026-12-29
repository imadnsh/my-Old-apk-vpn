.class public interface abstract LO10;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final V8:LyV0;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, LyV0;

    const/16 v1, 0x15

    invoke-direct {v0, v1}, LyV0;-><init>(I)V

    sput-object v0, LO10;->V8:LyV0;

    return-void
.end method


# virtual methods
.method public abstract a(Ldx;Ljava/util/ArrayList;)V
.end method

.method public abstract c(Lmt;)V
.end method
