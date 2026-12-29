.class public interface abstract Lqk0;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LuO;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, LuO;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    new-instance v1, LRP;

    const/4 v2, 0x0

    invoke-direct {v1, v2}, LRP;-><init>(I)V

    iput-object v1, v0, LuO;->b:LRP;

    sput-object v0, Lqk0;->a:LuO;

    return-void
.end method
