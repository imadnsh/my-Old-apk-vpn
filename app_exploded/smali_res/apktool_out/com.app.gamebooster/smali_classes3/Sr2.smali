.class public abstract LSr2;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Li62;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Li62;

    sget-object v1, LTr2;->a:Lls2;

    invoke-interface {v1}, Lls2;->getWebkitToCompatConverter()Lorg/chromium/support_lib_boundary/WebkitToCompatConverterBoundaryInterface;

    move-result-object v1

    invoke-direct {v0, v1}, Li62;-><init>(Ljava/lang/Object;)V

    sput-object v0, LSr2;->a:Li62;

    return-void
.end method
