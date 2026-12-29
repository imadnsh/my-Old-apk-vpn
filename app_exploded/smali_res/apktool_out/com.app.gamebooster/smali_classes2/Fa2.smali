.class public abstract LFa2;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field private static final SYSTEM_TICKER:LFa2;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, LEa2;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, LFa2;->SYSTEM_TICKER:LFa2;

    return-void
.end method

.method public static systemTicker()LFa2;
    .locals 1

    sget-object v0, LFa2;->SYSTEM_TICKER:LFa2;

    return-object v0
.end method


# virtual methods
.method public abstract read()J
.end method
