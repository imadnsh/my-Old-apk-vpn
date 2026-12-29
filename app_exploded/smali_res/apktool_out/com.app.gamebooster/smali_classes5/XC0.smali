.class public final LXC0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LyH0;


# static fields
.field public static final b:LKH0;


# instance fields
.field public final a:Ljava/util/ArrayList;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, LKH0;

    const-class v1, LXC0;

    sget-object v2, LIF1;->a:LJF1;

    invoke-virtual {v2, v1}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v1

    invoke-direct {v0, v1}, LKH0;-><init>(LXD0;)V

    sput-object v0, LXC0;->b:LKH0;

    return-void
.end method

.method public constructor <init>()V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/util/ArrayList;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    iput-object v0, p0, LXC0;->a:Ljava/util/ArrayList;

    return-void
.end method


# virtual methods
.method public final getType()LKH0;
    .locals 1

    sget-object v0, LXC0;->b:LKH0;

    return-object v0
.end method
