.class public final Lwr;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final synthetic a:Lwr;

.field public static final b:Ljava/lang/Object;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lwr;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Lwr;->a:Lwr;

    sget-object v0, LOM0;->b:LOM0;

    sget-object v1, Lhh;->d:Lhh;

    invoke-static {v0, v1}, Ls81;->V(LOM0;Lte0;)Lkotlin/Lazy;

    move-result-object v0

    sput-object v0, Lwr;->b:Ljava/lang/Object;

    return-void
.end method
