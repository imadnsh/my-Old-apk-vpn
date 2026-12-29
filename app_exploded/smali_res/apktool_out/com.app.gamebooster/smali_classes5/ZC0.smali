.class public final LZC0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LDH0;


# static fields
.field public static final a:LKH0;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, LKH0;

    const-class v1, LZC0;

    sget-object v2, LIF1;->a:LJF1;

    invoke-virtual {v2, v1}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v1

    invoke-direct {v0, v1}, LKH0;-><init>(LXD0;)V

    sput-object v0, LZC0;->a:LKH0;

    return-void
.end method


# virtual methods
.method public final getType()LKH0;
    .locals 1

    sget-object v0, LZC0;->a:LKH0;

    return-object v0
.end method
