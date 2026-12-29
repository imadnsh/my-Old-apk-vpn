.class public final LvU0;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final b:LvU0;


# instance fields
.field public final a:LYU0;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, LvU0;

    invoke-direct {v0}, LvU0;-><init>()V

    sput-object v0, LvU0;->b:LvU0;

    return-void
.end method

.method public constructor <init>()V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, LYU0;

    const/16 v1, 0x14

    invoke-direct {v0, v1}, LYU0;-><init>(I)V

    iput-object v0, p0, LvU0;->a:LYU0;

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/String;)LuU0;
    .locals 1

    if-nez p1, :cond_0

    const/4 p1, 0x0

    return-object p1

    :cond_0
    iget-object v0, p0, LvU0;->a:LYU0;

    invoke-virtual {v0, p1}, LYU0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LuU0;

    return-object p1
.end method
