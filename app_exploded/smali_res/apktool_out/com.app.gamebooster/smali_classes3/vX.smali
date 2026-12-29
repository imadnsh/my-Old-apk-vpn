.class public interface abstract LvX;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LtX;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, LtX;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, LvX;->a:LtX;

    return-void
.end method


# virtual methods
.method public a(LrX;Landroidx/media3/common/Format;)LuX;
    .locals 0

    sget-object p1, LuX;->U8:LHT;

    return-object p1
.end method

.method public abstract b(Landroid/os/Looper;Lup1;)V
.end method

.method public abstract c(LrX;Landroidx/media3/common/Format;)LoX;
.end method

.method public abstract d(Landroidx/media3/common/Format;)I
.end method

.method public prepare()V
    .locals 0

    return-void
.end method

.method public release()V
    .locals 0

    return-void
.end method
