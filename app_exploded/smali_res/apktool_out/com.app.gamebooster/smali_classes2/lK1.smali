.class public final LlK1;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LlK1;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, LlK1;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, LlK1;->a:LlK1;

    return-void
.end method


# virtual methods
.method public final a()Lfh0;
    .locals 2

    new-instance v0, LXs2;

    sget-object v1, LKT;->a:LKT;

    invoke-direct {v0, v1}, LXs2;-><init>(LNT;)V

    return-object v0
.end method
